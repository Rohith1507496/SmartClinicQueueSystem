package com.clinic.queue.controller;

import com.clinic.queue.dto.AppointmentRequest;
import com.clinic.queue.dto.AppointmentResponse;
import com.clinic.queue.dto.PagedResponse;
import com.clinic.queue.entity.Appointment;
import com.clinic.queue.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping("/book/{userId}")
    public ResponseEntity<Appointment> bookAppointment(
            @PathVariable Long userId,
            @Valid @RequestBody AppointmentRequest request) {

        return ResponseEntity.ok(
                appointmentService.bookAppointment(userId, request));
    }

    @DeleteMapping("/{appointmentId}/cancel/{userId}")
    public ResponseEntity<String> cancelAppointment(
            @PathVariable Long appointmentId,
            @PathVariable Long userId) {

        appointmentService.cancelAppointment(appointmentId, userId);
        return ResponseEntity.ok("Appointment cancelled successfully.");
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<PagedResponse<AppointmentResponse>> getPatientAppointments(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                appointmentService.getPatientAppointments(userId, page, size));
    }

    @GetMapping("/all")
    public ResponseEntity<PagedResponse<AppointmentResponse>> getAllAppointments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                appointmentService.getAllAppointments(page, size));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<PagedResponse<AppointmentResponse>> getDoctorAppointments(
            @PathVariable Long doctorId,
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                appointmentService.getDoctorAppointments(
                        doctorId, start, end, page, size));
    }

    @GetMapping("/{doctorId}/search/{appointmentId}")
    public ResponseEntity<Appointment> findAppointmentInDaySchedule(
            @PathVariable Long doctorId,
            @PathVariable Long appointmentId,
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end) {

        return ResponseEntity.ok(
                appointmentService.findInDaySchedule(
                        doctorId, start, end, appointmentId));
    }
}