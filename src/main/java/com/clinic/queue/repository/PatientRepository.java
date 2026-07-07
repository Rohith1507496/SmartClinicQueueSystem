// FILE: src/main/java/com/clinic/queue/repository/PatientRepository.java
package com.clinic.queue.repository;

import com.clinic.queue.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByUserId(Long userId);
}