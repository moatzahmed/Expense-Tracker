package com.efinance.expenseTracker.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @Size(max = 255)String name
        , @NotBlank @Size(min = 8) String password
        , @NotBlank @Email @Size(max = 255) String email) {

}
