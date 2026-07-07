// FILE: src/main/java/com/clinic/queue/dto/QueuePositionResponse.java
package com.clinic.queue.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class QueuePositionResponse {
    private Long appointmentId;
    private Long doctorId;
    private String doctorName;
    private int position;
    private int totalWaiting;
    private String status;
    private String estimatedWait;
}