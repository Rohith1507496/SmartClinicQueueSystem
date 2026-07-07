// FILE: src/main/java/com/clinic/queue/service/QueueService.java
package com.clinic.queue.service;

import com.clinic.queue.dsa.ClinicPriorityQueue;
import com.clinic.queue.dto.QueuePositionResponse;
import com.clinic.queue.entity.Appointment;
import com.clinic.queue.entity.Doctor;
import com.clinic.queue.entity.Patient;
import com.clinic.queue.entity.QueueEntry;
import com.clinic.queue.enums.QueueStatus;
import com.clinic.queue.exception.BadRequestException;
import com.clinic.queue.exception.ResourceNotFoundException;
import com.clinic.queue.repository.AppointmentRepository;
import com.clinic.queue.repository.QueueEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QueueService {

    private final AppointmentRepository appointmentRepository;
    private final QueueEntryRepository queueEntryRepository;
    private final EmailService emailService;

    private final ConcurrentHashMap<Long, ClinicPriorityQueue<QueueEntry>> doctorQueues = new ConcurrentHashMap<>();

    private static final Comparator<QueueEntry> QUEUE_ORDER =
            Comparator.<QueueEntry>comparingInt(qe -> qe.getAppointment().getPriority().getRank())
                    .thenComparing(QueueEntry::getCheckedInAt);

    private ClinicPriorityQueue<QueueEntry> heapFor(Long doctorId) {
        return doctorQueues.computeIfAbsent(doctorId, id -> new ClinicPriorityQueue<>(QUEUE_ORDER));
    }

    @Transactional
    public QueuePositionResponse checkIn(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found: " + appointmentId));

        if (appointment.getStatus() != QueueStatus.WAITING) {
            throw new BadRequestException("Appointment is not eligible for check-in (status=" + appointment.getStatus() + ")");
        }

        QueueEntry entry = QueueEntry.builder()
                .appointment(appointment)
                .checkedInAt(LocalDateTime.now())
                .status(QueueStatus.WAITING)
                .build();
        entry = queueEntryRepository.save(entry);

        Long doctorId = appointment.getDoctor().getId();
        ClinicPriorityQueue<QueueEntry> heap = heapFor(doctorId);
        heap.insert(entry);

        QueuePositionResponse response = buildPositionResponse(entry, heap);

        Patient patient = appointment.getPatient();
        emailService.sendQueuePositionUpdate(
                patient.getUser().getEmail(), patient.getUser().getName(), response.getPosition(),
                appointment.getDoctor().getUser().getName(), response.getEstimatedWait());

        return response;
    }

    @Transactional
    public QueueEntry callNextPatient(Long doctorId) {
        ClinicPriorityQueue<QueueEntry> heap = heapFor(doctorId);
        if (heap.isEmpty()) {
            throw new BadRequestException("No patients waiting for this doctor");
        }
        QueueEntry next = heap.extractMin();
        next.setStatus(QueueStatus.IN_PROGRESS);
        next.getAppointment().setStatus(QueueStatus.IN_PROGRESS);
        queueEntryRepository.save(next);
        appointmentRepository.save(next.getAppointment());

        notifyUpcomingPatients(doctorId, heap);
        return next;
    }

    @Transactional
    public void completeAppointment(QueueEntry entry) {
        entry.setStatus(QueueStatus.COMPLETED);
        entry.getAppointment().setStatus(QueueStatus.COMPLETED);
        queueEntryRepository.save(entry);
        appointmentRepository.save(entry.getAppointment());
    }

    @Transactional
    public void leaveQueue(Long appointmentId) {
        QueueEntry entry = queueEntryRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("No active queue entry for appointment " + appointmentId));

        Long doctorId = entry.getAppointment().getDoctor().getId();
        ClinicPriorityQueue<QueueEntry> heap = heapFor(doctorId);
        heap.remove(entry);

        entry.setStatus(QueueStatus.CANCELLED);
        entry.getAppointment().setStatus(QueueStatus.CANCELLED);
        queueEntryRepository.save(entry);
        appointmentRepository.save(entry.getAppointment());
    }

    public QueuePositionResponse getPosition(Long appointmentId) {
        QueueEntry entry = queueEntryRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("No active queue entry for appointment " + appointmentId));

        Long doctorId = entry.getAppointment().getDoctor().getId();
        ClinicPriorityQueue<QueueEntry> heap = heapFor(doctorId);
        return buildPositionResponse(entry, heap);
    }

    public List<QueueEntry> snapshotForDoctor(Long doctorId) {
        ClinicPriorityQueue<QueueEntry> heap = heapFor(doctorId);
        return com.clinic.queue.dsa.SortUtil.mergeSort(heap.snapshot(), QUEUE_ORDER);
    }

    private QueuePositionResponse buildPositionResponse(QueueEntry entry, ClinicPriorityQueue<QueueEntry> heap) {
        int position = heap.positionOf(entry);
        int totalWaiting = heap.size();
        long estimatedMinutes = Math.max(0, (long) (position - 1) * 8);

        Doctor doctor = entry.getAppointment().getDoctor();
        return QueuePositionResponse.builder()
                .appointmentId(entry.getAppointment().getId())
                .doctorId(doctor.getId())
                .doctorName(doctor.getUser().getName())
                .position(position)
                .totalWaiting(totalWaiting)
                .status(entry.getStatus().name())
                .estimatedWait("~" + estimatedMinutes + " mins")
                .build();
    }

    private void notifyUpcomingPatients(Long doctorId, ClinicPriorityQueue<QueueEntry> heap) {
        List<QueueEntry> upcoming = com.clinic.queue.dsa.SortUtil.mergeSort(heap.snapshot(), QUEUE_ORDER)
                .stream().limit(2).collect(Collectors.toList());

        for (QueueEntry qe : upcoming) {
            Patient patient = qe.getAppointment().getPatient();
            String doctorName = qe.getAppointment().getDoctor().getUser().getName();
            emailService.sendYourTurnAlert(patient.getUser().getEmail(), patient.getUser().getName(), doctorName);
        }
    }
}