package com.clinic.queue.controller;

import com.clinic.queue.entity.Patient;
import com.clinic.queue.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService patientService;

    @GetMapping("/{patientId}")
    public ResponseEntity<Patient> getPatientById(
            @PathVariable Long patientId) {

        return ResponseEntity.ok(patientService.getById(patientId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Patient> getPatientByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(patientService.getByUserId(userId));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Patient> updatePatientProfile(
            @PathVariable Long userId,
            @RequestParam(required = false) String dateOfBirth,
            @RequestParam(required = false) String medicalRecordNumber,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String emergencyContact) {

        Patient patient = patientService.updateProfile(
                userId,
                dateOfBirth,
                medicalRecordNumber,
                address,
                emergencyContact);

        return ResponseEntity.ok(patient);
    }
}