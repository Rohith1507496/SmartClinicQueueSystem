// FILE: src/main/java/com/clinic/queue/entity/Doctor.java
package com.clinic.queue.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "doctors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private String specialization;

    @Column(nullable = false)
    private String department;

    @Builder.Default
    private int prioritySlotsPerDay = 5;

    @Builder.Default
    private boolean available = true;
}