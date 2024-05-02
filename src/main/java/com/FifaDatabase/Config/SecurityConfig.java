package com.FifaDatabase.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.FifaDatabase.Service.CustomAuthenticationSuccessHandler;
import com.FifaDatabase.Service.CustomLogoutSuccessHandler;
import com.FifaDatabase.Service.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Autowired
    private CustomLogoutSuccessHandler logoutSuccessHandler;
    
    @Autowired
    @Lazy
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private CustomAuthenticationSuccessHandler successHandler;

    @SuppressWarnings("deprecation")
@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())  
                .authorizeRequests(authorize -> authorize
                        .requestMatchers("/", "/index", "/search", "/css/**", "/js/**").permitAll()
                        .anyRequest().authenticated())  
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/perform_login")
                        .successHandler(successHandler)  
                        .failureUrl("/login?error=true")
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/perform_logout")
                        .logoutSuccessHandler(logoutSuccessHandler)
                        .logoutSuccessUrl("/index")
                        .deleteCookies("JSESSIONID") 
                        .permitAll())
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/error/access-denied"));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}