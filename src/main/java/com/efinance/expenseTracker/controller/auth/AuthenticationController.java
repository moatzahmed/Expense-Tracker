package com.efinance.expenseTracker.controller.auth;

import com.efinance.expenseTracker.dto.auth.LoginRequest;
import com.efinance.expenseTracker.dto.auth.RegisterRequest;
import com.efinance.expenseTracker.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest registerRequest) {
        return ResponseEntity.ok(authenticationService.register(registerRequest));
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest loginRequest) {
        var responseWrapper = authenticationService.login(loginRequest);
        return ResponseEntity
                .ok()
                .header("Authorization", (String) responseWrapper.get("jwt"))
                .body(responseWrapper.get("loginResponse"));
    }
}
