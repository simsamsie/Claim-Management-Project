package com.cts.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cts.handler.ResponseHandler;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MaximumClaimLimitReachedException.class)
    public ResponseEntity<Object> handleMaximumClaimLimit(
            MaximumClaimLimitReachedException ex) {

        log.error("Maximum claim limit reached", ex);

        return ResponseHandler.generateResponse(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST,
                null);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleRuntimeException(RuntimeException ex) {

        log.error("Runtime exception occurred", ex);

        return ResponseHandler.generateResponse(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST,
                null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleException(Exception ex) {

        log.error("Exception occurred", ex);

        return ResponseHandler.generateResponse(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR,
                null);
    }
}
