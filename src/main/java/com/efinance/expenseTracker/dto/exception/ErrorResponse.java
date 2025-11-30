package com.efinance.expenseTracker.dto.exception;

import com.efinance.expenseTracker.exceptions.BaseException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@NoArgsConstructor
@Data
public class ErrorResponse {
    private String errorCode;
    private String message;
    private int status;
    private Instant timestamp;
    private String path;

    public ErrorResponse(BaseException ex , HttpServletRequest request) {
        this.setErrorCode(ex.getErrorCode());
        this.setMessage(ex.getMessage());
        this.setStatus(ex.getStatus().value());
        this.setTimestamp(Instant.now());
        this.setPath(request.getRequestURI());
    }
}