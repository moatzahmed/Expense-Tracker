package com.efinance.expenseTracker.security;

import com.efinance.expenseTracker.model.User;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@EqualsAndHashCode(of = "username")
public class CustomUserDetails implements UserDetails {
    private final Long customerId;
    private final String username;   // we’ll use email as username
    private final String password;
    private final boolean isEnabled;

    // account flags (tune as needed)
    private final boolean accountNonExpired = true;
    private final boolean accountNonLocked = true;
    private final boolean credentialsNonExpired = true;

    private CustomUserDetails(Long customerId,
                              String username,
                              String password,
                              boolean isEnabled) {
        this.customerId = customerId;
        this.username = username;
        this.password = password;
        this.isEnabled = isEnabled;
    }

    public static CustomUserDetails from(User u) {


        return new CustomUserDetails(
                u.getId(),
                u.getEmail(),
                u.getPassword(),
                true
        );
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }
}
