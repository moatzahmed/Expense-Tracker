package com.efinance.expenseTracker.exceptions;

import org.springframework.http.HttpStatus;

public class EntityAlreadyExistException extends BaseException{

    public EntityAlreadyExistException(String message, String errorCode, HttpStatus status) {
        super(message, errorCode, status);
    }
}
