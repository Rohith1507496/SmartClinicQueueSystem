// FILE: src/main/java/com/clinic/queue/dto/AppointmentRequest.java
package com.clinic.queue.dto;

import com.clinic.queue.enums.Priority;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentRequest {

    @NotNull
    private Long doctorId;

    @NotNull
    @Future
    private LocalDateTime scheduledTime;

    private Priority priority;

    private String reasonForVisit;
}