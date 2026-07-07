// FILE: src/main/java/com/clinic/queue/dto/AuthResponse.java
package com.clinic.queue.dto;

import com.clinic.queue.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String tokenType;
    private Long userId;
    private String name;
    private Role role;
}