package com.FifaDatabase.Service;


import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class CustomAuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JdbcTemplate jdbcTemplate;

    
    public CustomAuthenticationSuccessHandler(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        setDefaultTargetUrl("/favorites");
    }

    
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, 
                                        Authentication authentication) throws IOException, ServletException {
        
        String username = authentication.getName();
        
       
        String sql = "UPDATE users SET active = TRUE WHERE email = ?";
        jdbcTemplate.update(sql, username);

        response.sendRedirect("/favorites");
        
    }
}