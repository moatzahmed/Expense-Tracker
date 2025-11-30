package com.efinance.expenseTracker.exceptions;

import org.springframework.http.HttpStatus;

public class NotAuthenticatedException extends BaseException {
    public NotAuthenticatedException(String message, String errorCode, HttpStatus status) {
        super(message, errorCode, status);
    }
}
