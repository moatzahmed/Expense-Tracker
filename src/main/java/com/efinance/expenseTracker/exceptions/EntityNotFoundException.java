package com.efinance.expenseTracker.exceptions;


import org.springframework.http.HttpStatus;

public class EntityNotFoundException extends BaseException{
    public EntityNotFoundException(String message, String errorCode, HttpStatus status) {
        super(message, errorCode, status);
    }
}
