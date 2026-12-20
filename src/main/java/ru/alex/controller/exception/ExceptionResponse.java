package ru.alex.controller.exception;

import java.time.LocalDateTime;

public class ExceptionResponse {
    private final int status;
    private final String massage;
    private final LocalDateTime timestamp;

    public ExceptionResponse(int status, String massage) {
        this.status = status;
        this.massage = massage;
        this.timestamp = LocalDateTime.now();
    }

    public int getStatus() {
        return status;
    }

    public String getMassage() {
        return massage;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
