package com.melodystream.authservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // ✅ Corrected CSRF disabling syntax
                .cors(cors -> cors.configure(http)) // ✅ Ensures frontend can call APIs
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login", "/api/auth/signup", "/api/songs", "/api/songs/**").permitAll() // ✅ Allow login & signup & songs
                        .anyRequest().authenticated() // ✅ Other routes require authentication
                )
                .sessionManagement(session -> session.disable()) // ✅ Disabling session state (if needed)
                .securityContext(securityContext -> securityContext.disable()) // ✅ Correctly disable HTTP Basic Authentication

                .httpBasic(basic -> basic.disable()); // ✅ Properly disable Basic Auth

        return http.build();
    }
}
