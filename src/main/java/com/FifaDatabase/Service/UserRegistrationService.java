package com.FifaDatabase.Service;


import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;


    public UserRegistrationService(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerNewUser(String email, String password) {
        String encryptedPassword = passwordEncoder.encode(password);
        jdbcTemplate.update("INSERT INTO users (email, password) VALUES (?, ?)", email, encryptedPassword);
    }
}
