package com.example.online_voting_system.Entity;

import java.time.LocalDateTime;

public class ErrorResponse {
    private LocalDateTime time;
    private String message;
    private int status;

    public ErrorResponse( String message, int status) {
        this.message = message;
        this.status = status;
        this.time = LocalDateTime.now();


    }

    public LocalDateTime getLocalDateTime() {
        return time;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

}
