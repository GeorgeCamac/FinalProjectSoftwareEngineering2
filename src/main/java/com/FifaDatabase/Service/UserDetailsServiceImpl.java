package com.FifaDatabase.Service;

import org.hibernate.validator.internal.util.stereotypes.Lazy;

import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Collections;
import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final JdbcTemplate jdbcTemplate;
    @Lazy
    private final PasswordEncoder passwordEncoder;

    
    public UserDetailsServiceImpl(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        String query = "SELECT email, password, active FROM users WHERE email = ?";

        @SuppressWarnings("deprecation")
        List<UserDetails> users = jdbcTemplate.query(query, new Object[]{email}, (rs, rowNum) -> {
            String dbEmail = rs.getString("email");
            String password = rs.getString("password");
            boolean enabled = rs.getBoolean("active");
            List<GrantedAuthority> authorities = Collections.singletonList(new SimpleGrantedAuthority("USER"));
            return new User(dbEmail, password, enabled, true, true, true, authorities);
        });

        if (users.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + email);
        }

        return users.get(0);
    }
}
