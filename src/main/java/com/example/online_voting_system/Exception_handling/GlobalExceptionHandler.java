package com.example.online_voting_system.Exception_handling;

import com.example.online_voting_system.Entity.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ErrorResponse handleException(UserNotFoundException e){
        return new ErrorResponse(e.getMessage(), 404);
    }
}
