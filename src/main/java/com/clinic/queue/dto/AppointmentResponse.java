package com.clinic.queue.dto;

import com.clinic.queue.enums.Priority;
import com.clinic.queue.enums.QueueStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AppointmentResponse {

    private Long id;

    private Long patientId;
    private String patientName;

    private Long doctorId;
    private String doctorName;

    private LocalDateTime scheduledTime;

    private Priority priority;

    private QueueStatus status;

    private String reasonForVisit;

    private LocalDateTime createdAt;
}