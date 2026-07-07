// FILE: src/main/java/com/clinic/queue/repository/AppointmentRepository.java
package com.clinic.queue.repository;

import com.clinic.queue.entity.Appointment;
import com.clinic.queue.enums.QueueStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    Page<Appointment> findByPatientId(Long patientId, Pageable pageable);

    Page<Appointment> findByDoctorIdAndScheduledTimeBetween(
            Long doctorId,
            LocalDateTime start,
            LocalDateTime end,
            Pageable pageable
    );

    List<Appointment> findByDoctorIdAndStatusAndScheduledTimeBetween(
            Long doctorId,
            QueueStatus status,
            LocalDateTime start,
            LocalDateTime end
    );
}