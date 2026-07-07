// FILE: src/main/java/com/clinic/queue/exception/ResourceNotFoundException.java
package com.clinic.queue.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}