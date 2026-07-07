package com.clinic.queue.service;

import com.clinic.queue.dto.AppointmentRequest;
import com.clinic.queue.dto.AppointmentResponse;
import com.clinic.queue.dto.PagedResponse;
import com.clinic.queue.entity.Appointment;
import com.clinic.queue.entity.Doctor;
import com.clinic.queue.entity.Patient;
import com.clinic.queue.enums.Priority;
import com.clinic.queue.enums.QueueStatus;
import com.clinic.queue.exception.BadRequestException;
import com.clinic.queue.exception.ResourceNotFoundException;
import com.clinic.queue.repository.AppointmentRepository;
import com.clinic.queue.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientService patientService;
    private final EmailService emailService;

    private static final DateTimeFormatter DISPLAY_FMT =
            DateTimeFormatter.ofPattern("EEE, MMM d yyyy 'at' h:mm a");

    @Transactional
    public Appointment bookAppointment(Long userId, AppointmentRequest request) {

        Patient patient = patientService.resolvePatientForUser(userId);

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor not found: " + request.getDoctorId()));

        if (!doctor.isAvailable()) {
            throw new BadRequestException(
                    "This doctor is not currently accepting appointments");
        }

        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .scheduledTime(request.getScheduledTime())
                .priority(request.getPriority() != null
                        ? request.getPriority()
                        : Priority.NORMAL)
                .reasonForVisit(request.getReasonForVisit())
                .build();

        appointment = appointmentRepository.save(appointment);

        emailService.sendAppointmentConfirmation(
                patient.getUser().getEmail(),
                patient.getUser().getName(),
                doctor.getUser().getName(),
                appointment.getScheduledTime().format(DISPLAY_FMT)
        );

        return appointment;
    }

    @Transactional
    public void cancelAppointment(Long appointmentId, Long requestingUserId) {

        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Appointment not found: " + appointmentId));

        if (!appointment.getPatient().getUser().getId().equals(requestingUserId)) {
            throw new BadRequestException(
                    "You can only cancel your own appointments");
        }

        appointment.setStatus(QueueStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }

    public PagedResponse<AppointmentResponse> getPatientAppointments(
            Long userId,
            int page,
            int size) {

        Patient patient = patientService.resolvePatientForUser(userId);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "scheduledTime"));

        Page<Appointment> result =
                appointmentRepository.findByPatientId(
                        patient.getId(),
                        pageable);

        return toPagedResponse(result);
    }

    public PagedResponse<AppointmentResponse> getAllAppointments(
            int page,
            int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "scheduledTime"));

        Page<Appointment> result =
                appointmentRepository.findAll(pageable);

        return toPagedResponse(result);
    }

    public PagedResponse<AppointmentResponse> getDoctorAppointments(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.ASC, "scheduledTime"));

        Page<Appointment> result =
                appointmentRepository.findByDoctorIdAndScheduledTimeBetween(
                        doctorId,
                        start,
                        end,
                        pageable);

        return toPagedResponse(result);
    }

    public Appointment findInDaySchedule(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end,
            Long appointmentId) {

        List<Appointment> dayAppointments =
                appointmentRepository.findByDoctorIdAndStatusAndScheduledTimeBetween(
                        doctorId,
                        QueueStatus.WAITING,
                        start,
                        end);

        List<Appointment> sorted =
                com.clinic.queue.dsa.SortUtil.mergeSort(
                        dayAppointments,
                        java.util.Comparator.comparingLong(Appointment::getId));

        int index =
                com.clinic.queue.dsa.SearchUtil.binarySearchById(
                        sorted,
                        appointmentId,
                        Appointment::getId);

        if (index == -1) {
            throw new ResourceNotFoundException(
                    "Appointment " + appointmentId + " not found.");
        }

        return sorted.get(index);
    }

    private PagedResponse<AppointmentResponse> toPagedResponse(
            Page<Appointment> page) {

        List<AppointmentResponse> responses = page.getContent()
                .stream()
                .map(this::convertToResponse)
                .toList();

        return PagedResponse.<AppointmentResponse>builder()
                .content(responses)
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }

    private AppointmentResponse convertToResponse(
            Appointment appointment) {

        return AppointmentResponse.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatient().getId())
                .patientName(appointment.getPatient().getUser().getName())
                .doctorId(appointment.getDoctor().getId())
                .doctorName(appointment.getDoctor().getUser().getName())
                .scheduledTime(appointment.getScheduledTime())
                .priority(appointment.getPriority())
                .status(appointment.getStatus())
                .reasonForVisit(appointment.getReasonForVisit())
                .createdAt(appointment.getCreatedAt())
                .build();
    }
}