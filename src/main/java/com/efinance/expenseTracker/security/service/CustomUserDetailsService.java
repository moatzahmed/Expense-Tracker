package com.efinance.expenseTracker.security.service;

import com.efinance.expenseTracker.exceptions.EntityNotFoundException;
import com.efinance.expenseTracker.model.User;
import com.efinance.expenseTracker.repository.UserRepository;
import com.efinance.expenseTracker.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new EntityNotFoundException("The User With email :" + email + " isn't exist", "404", HttpStatus.NOT_FOUND));
        //i should here return custom user details
        return CustomUserDetails.from(user);
    }
}
