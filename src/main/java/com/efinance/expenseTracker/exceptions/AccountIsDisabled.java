package com.efinance.expenseTracker.exceptions;

import org.springframework.http.HttpStatus;

public class AccountIsDisabled extends BaseException {

    public AccountIsDisabled(String message, String errorCode, HttpStatus status) {
        super(message, errorCode, status);
    }
}
