package com.efinance.expenseTracker.exceptions;

import org.springframework.http.HttpStatus;

public class NotAuthorizedException extends BaseException {
    public NotAuthorizedException(String message, String errorCode, HttpStatus status) {
        super(message, errorCode, status);
    }
}
