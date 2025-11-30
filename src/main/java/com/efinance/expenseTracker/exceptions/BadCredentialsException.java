package com.efinance.expenseTracker.exceptions;

import org.springframework.http.HttpStatus;

public class BadCredentialsException extends BaseException {


    public BadCredentialsException(String message, String errorCode, HttpStatus status) {
        super(message, errorCode, status);
    }
}
