package com.efinance.expenseTracker.security.util;

import com.efinance.expenseTracker.exceptions.NotAuthenticatedException;
import com.efinance.expenseTracker.security.CustomUserDetails;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

public class SecurityUtils {
    public static UserDetails getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                authentication instanceof AnonymousAuthenticationToken) {
            throw new NotAuthenticatedException("User is not authenticated", "401", HttpStatus.UNAUTHORIZED);
        }
        return (CustomUserDetails) authentication.getPrincipal();
    }
}