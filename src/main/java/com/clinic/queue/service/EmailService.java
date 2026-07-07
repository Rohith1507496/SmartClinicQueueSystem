// FILE: src/main/java/com/clinic/queue/service/EmailService.java
package com.clinic.queue.service;

import com.clinic.queue.dsa.PatientQueue;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.from}")
    private String fromAddress;

    private final PatientQueue<NotificationJob> outbox = new PatientQueue<>();

    private record NotificationJob(String to, String subject, String body) {
    }

    @Async("notificationExecutor")
    public void sendQueuePositionUpdate(String to, String patientName, int position, String doctorName, String estimatedWait) {
        String subject = "Your Clinic Queue Update";
        String body = String.format(
                "Hi %s,%n%nYou are now #%d in line to see %s.%nEstimated wait: %s.%n%nWe'll notify you again as your turn approaches.",
                patientName, position, doctorName, estimatedWait);
        enqueueAndFlush(to, subject, body);
    }

    @Async("notificationExecutor")
    public void sendAppointmentConfirmation(String to, String patientName, String doctorName, String scheduledTime) {
        String subject = "Appointment Confirmed";
        String body = String.format(
                "Hi %s,%n%nYour appointment with %s is confirmed for %s.%nPlease check in at the clinic 10 minutes early.",
                patientName, doctorName, scheduledTime);
        enqueueAndFlush(to, subject, body);
    }

    @Async("notificationExecutor")
    public void sendYourTurnAlert(String to, String patientName, String doctorName) {
        String subject = "It's Almost Your Turn!";
        String body = String.format(
                "Hi %s,%n%nPlease head to %s's room now — you're next in line.",
                patientName, doctorName);
        enqueueAndFlush(to, subject, body);
    }

    private void enqueueAndFlush(String to, String subject, String body) {
        NotificationJob job = new NotificationJob(to, subject, body);
        synchronized (outbox) {
            outbox.enqueue(job);
            while (!outbox.isEmpty()) {
                NotificationJob next = outbox.dequeue();
                deliver(next);
            }
        }
    }

    private void deliver(NotificationJob job) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(job.to());
            message.setSubject(job.subject());
            message.setText(job.body());
            mailSender.send(message);
        } catch (Exception ex) {
            log.warn("Failed to send email to {}: {}", job.to(), ex.getMessage());
        }
    }

    public void sendSms(String phoneNumber, String message) {
        log.info("[SMS to {}]: {}", phoneNumber, message);
    }
}