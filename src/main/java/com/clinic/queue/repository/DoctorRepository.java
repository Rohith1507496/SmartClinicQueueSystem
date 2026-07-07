// FILE: src/main/java/com/clinic/queue/repository/DoctorRepository.java
package com.clinic.queue.repository;

import com.clinic.queue.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByUserId(Long userId);
    java.util.List<Doctor> findByDepartmentIgnoreCase(String department);
}