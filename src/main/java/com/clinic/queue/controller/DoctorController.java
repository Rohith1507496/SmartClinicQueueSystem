package com.clinic.queue.controller;

import com.clinic.queue.entity.Doctor;
import com.clinic.queue.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> createDoctor(
            @RequestBody Doctor doctor) {

        return ResponseEntity.ok(
                doctorService.create(doctor));
    }

    @GetMapping("/{doctorId}")
    public ResponseEntity<Doctor> getDoctorById(
            @PathVariable Long doctorId) {

        return ResponseEntity.ok(
                doctorService.getById(doctorId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Doctor> getDoctorByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                doctorService.getByUserId(userId));
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {

        return ResponseEntity.ok(
                doctorService.listAll());
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<List<Doctor>> getDoctorsByDepartment(
            @PathVariable String department) {

        return ResponseEntity.ok(
                doctorService.listByDepartment(department));
    }

    @PutMapping("/{doctorId}/availability")
    public ResponseEntity<Doctor> updateAvailability(
            @PathVariable Long doctorId,
            @RequestParam boolean available) {

        return ResponseEntity.ok(
                doctorService.setAvailability(doctorId, available));
    }
}