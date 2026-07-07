package com.clinic.queue.controller;

import com.clinic.queue.dto.QueuePositionResponse;
import com.clinic.queue.entity.QueueEntry;
import com.clinic.queue.service.QueueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/queue")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class QueueController {

    private final QueueService queueService;

    @PostMapping("/checkin/{appointmentId}")
    public ResponseEntity<QueuePositionResponse> checkIn(
            @PathVariable Long appointmentId) {

        return ResponseEntity.ok(queueService.checkIn(appointmentId));
    }

    @PostMapping("/next/{doctorId}")
    public ResponseEntity<QueueEntry> callNextPatient(
            @PathVariable Long doctorId) {

        return ResponseEntity.ok(queueService.callNextPatient(doctorId));
    }

    @GetMapping("/position/{appointmentId}")
    public ResponseEntity<QueuePositionResponse> getQueuePosition(
            @PathVariable Long appointmentId) {

        return ResponseEntity.ok(queueService.getPosition(appointmentId));
    }

    @DeleteMapping("/leave/{appointmentId}")
    public ResponseEntity<String> leaveQueue(
            @PathVariable Long appointmentId) {

        queueService.leaveQueue(appointmentId);
        return ResponseEntity.ok("Patient left the queue successfully.");
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<QueueEntry>> getDoctorQueue(
            @PathVariable Long doctorId) {

        return ResponseEntity.ok(queueService.snapshotForDoctor(doctorId));
    }
}