package com.efinance.expenseTracker.service;

import com.efinance.expenseTracker.dto.auth.LoginRequest;
import com.efinance.expenseTracker.dto.auth.LoginResponse;
import com.efinance.expenseTracker.dto.auth.RegisterRequest;
import com.efinance.expenseTracker.dto.auth.RegisterResponse;
import com.efinance.expenseTracker.exceptions.EntityAlreadyExistException;
import com.efinance.expenseTracker.model.Customer;
import com.efinance.expenseTracker.model.User;
import com.efinance.expenseTracker.repository.CustomerRepository;
import com.efinance.expenseTracker.repository.UserRepository;
import com.efinance.expenseTracker.security.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepo;
    private final CustomerRepository customerRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public RegisterResponse register(RegisterRequest request) {

        if (userRepo.existsByEmail(request.email())) {
            throw new EntityAlreadyExistException("User Already Exist", "409", HttpStatus.CONFLICT);
        }
        User user = User.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .build();
        Customer customer = Customer.builder()
                .name(request.name())
                .user(user)
                .build();
        userRepo.save(user);
        customerRepo.save(customer);
        return new RegisterResponse(customer.getId(), customer.getName(), user.getEmail());
    }

    public Map<String, Object> login(LoginRequest request) {
        String email = request.username();
        String rawPassword = request.password();
        Authentication authRequest = UsernamePasswordAuthenticationToken.unauthenticated(email, rawPassword);
        Authentication authResult = authenticationManager.authenticate(authRequest);

        String token = jwtService.generateToken(email, Map.of(
                "sub", email
        ));

        return Map.of(
                "loginResponse", new LoginResponse("Login Successful :)")
                , "jwt", token
        );
    }

}
