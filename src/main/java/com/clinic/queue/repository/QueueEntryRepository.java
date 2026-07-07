// FILE: src/main/java/com/clinic/queue/repository/QueueEntryRepository.java
package com.clinic.queue.repository;

import com.clinic.queue.entity.QueueEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QueueEntryRepository extends JpaRepository<QueueEntry, Long> {
    Optional<QueueEntry> findByAppointmentId(Long appointmentId);
}