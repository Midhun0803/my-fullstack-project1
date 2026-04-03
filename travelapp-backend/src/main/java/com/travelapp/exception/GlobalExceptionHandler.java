package com.travelapp.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiError> handleRuntimeException(
            RuntimeException ex,
            HttpServletRequest request) {

    	ApiError error = new ApiError(
    	        LocalDateTime.now(),
    	        HttpStatus.BAD_REQUEST.value(),
    	        "Bad Request",
    	        ex.getMessage(),
    	        request.getRequestURI()
    	);

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

   
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneralException(
            Exception ex,
            HttpServletRequest request) {

    	ApiError error = new ApiError(
    	        LocalDateTime.now(),
    	        HttpStatus.INTERNAL_SERVER_ERROR.value(),
    	        "Internal Server Error",
    	        ex.getMessage(),
    	        request.getRequestURI()
    	);
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

