// FILE: src/main/java/com/clinic/queue/exception/UnauthorizedException.java
package com.clinic.queue.exception;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}