// FILE: src/main/java/com/clinic/queue/exception/BadRequestException.java
package com.clinic.queue.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}