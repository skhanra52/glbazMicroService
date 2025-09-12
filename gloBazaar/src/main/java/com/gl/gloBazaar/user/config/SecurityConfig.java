package com.gl.gloBazaar.user.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated() // all requests need login
                )
                .httpBasic(httpBasic -> {} ) // modern way, replaces deprecated httpBasic()
                .csrf(csrf -> csrf.disable()); // disable CSRF for APIs
        return http.build();
    }
}
