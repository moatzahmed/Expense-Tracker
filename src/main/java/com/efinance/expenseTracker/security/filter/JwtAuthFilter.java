package com.efinance.expenseTracker.security.filter;

import com.efinance.expenseTracker.security.CustomUserDetails;
import com.efinance.expenseTracker.security.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String token = request.getHeader("Authorization");
        if (token != null) {
            try {
                Jws<Claims> jwt = jwtService.parseToken(token);
                Claims claims = jwt.getBody();
                String username = claims.getSubject();

                CustomUserDetails userDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(username);

                Authentication authentication = UsernamePasswordAuthenticationToken.authenticated(userDetails, null, null);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            } catch (Exception e) {
                SecurityContextHolder.clearContext();
            }

        }

        filterChain.doFilter(request, response);


    }
}
