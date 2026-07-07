// FILE: src/main/java/com/clinic/queue/service/PatientService.java
package com.clinic.queue.service;

import java.time.LocalDate;
import com.clinic.queue.entity.Patient;
import com.clinic.queue.entity.User;
import com.clinic.queue.exception.ResourceNotFoundException;
import com.clinic.queue.repository.PatientRepository;
import com.clinic.queue.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Transactional
    public Patient resolvePatientForUser(Long userId) {
        return patientRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
                    Patient newPatient = Patient.builder()
                            .user(user)
                            .build();
                    return patientRepository.save(newPatient);
                });
    }

    public Patient getById(Long patientId) {
        return patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));
    }

    public Patient getByUserId(Long userId) {
        return patientRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient profile not found for user: " + userId));
    }

    @Transactional
public Patient updateProfile(Long userId,
                             String dateOfBirth,
                             String medicalRecordNumber,
                             String address,
                             String emergencyContact) {

    Patient patient = resolvePatientForUser(userId);

    if (dateOfBirth != null) {
        patient.setDateOfBirth(LocalDate.parse(dateOfBirth));
    }

    if (medicalRecordNumber != null) {
        patient.setMedicalRecordNumber(medicalRecordNumber);
    }

    if (address != null) {
        patient.setAddress(address);
    }

    if (emergencyContact != null) {
        patient.setEmergencyContact(emergencyContact);
    }

    return patientRepository.save(patient);
}
}