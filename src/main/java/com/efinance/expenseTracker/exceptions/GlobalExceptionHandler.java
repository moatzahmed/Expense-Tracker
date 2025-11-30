package com.efinance.expenseTracker.exceptions;


import com.efinance.expenseTracker.dto.exception.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFoundException(EntityNotFoundException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(ex, request);
        System.out.println("handleUserNotFoundException");
        return new ResponseEntity<>(error, ex.getStatus());
    }

    @ExceptionHandler(EntityAlreadyExistException.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyExistsException(EntityAlreadyExistException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(ex, request);
        return new ResponseEntity<>(error, ex.getStatus());
    }

    @ExceptionHandler(AccountIsDisabled.class)
    public ResponseEntity<ErrorResponse> handleAccountIsDisabledException(AccountIsDisabled ex, HttpServletRequest request) {
        System.out.println("handleAccountIsDisabledException");
        ErrorResponse error = new ErrorResponse(ex, request);
        return new ResponseEntity<>(error, ex.getStatus());
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentialsException(BadCredentialsException ex, HttpServletRequest request) {
        System.out.println("handleBadCredentialsException");
        ErrorResponse error = new ErrorResponse(ex, request);
        return new ResponseEntity<>(error, ex.getStatus());
    }

    // Handles @Valid @RequestBody errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpServletRequest request) {
        ErrorResponse err = new ErrorResponse();
        err.setPath(request.getRequestURI());
        err.setMessage(ex.getMessage());
        err.setErrorCode("400");
        err.setStatus(HttpStatus.BAD_REQUEST.value());
        err.setTimestamp(Instant.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }

    // Handles @Valid on path variables, request params, etc.
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest request) {
        ErrorResponse err = new ErrorResponse();
        err.setPath(request.getRequestURI());
        err.setMessage(ex.getMessage());
        err.setErrorCode("400");
        err.setStatus(HttpStatus.BAD_REQUEST.value());
        err.setTimestamp(Instant.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
    }

    @ExceptionHandler(NotAuthenticatedException.class)
    public ResponseEntity<ErrorResponse> handleNotAuthenticatedException(NotAuthenticatedException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse(ex, request);
        return new ResponseEntity<>(error, ex.getStatus());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleNotAuthenticatedException(HttpMessageNotReadableException ex, HttpServletRequest request) {
        ErrorResponse error = new ErrorResponse();
        error.setMessage(ex.getMessage());
        error.setErrorCode("400");
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setTimestamp(Instant.now());
        error.setPath(request.getRequestURI());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

}
