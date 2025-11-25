package com.ayten.productivity_api.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable()) // modern syntax
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/**").permitAll() // allow everything
            )
            .formLogin(form -> form.disable()) // disable login page
            .httpBasic(basic -> basic.disable()); // disable basic auth

        return http.build();
    }
}
