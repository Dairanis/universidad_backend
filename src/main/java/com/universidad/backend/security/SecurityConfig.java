package com.universidad.backend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(Customizer.withDefaults())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth

            	    // Login libre
            	    .requestMatchers("/api/auth/**").permitAll()

            	    // ALUMNO y DOCENTE (más específico PRIMERO)
            	    .requestMatchers("/api/notas/alumno/**")
            	        .hasAnyRole("ALUMNO", "DOCENTE")

            	    // SOLO DOCENTE
            	    .requestMatchers("/api/notas/**")
            	        .hasRole("DOCENTE")

            	    .requestMatchers("/api/cursos/**")
            	        .hasRole("DOCENTE")

            	    // Lo demás autenticado
            	    .anyRequest().authenticated()
            	)

            // Necesario para AuthenticationManager (login)
            .httpBasic(Customizer.withDefaults());

        // Filtro JWT antes del UsernamePasswordAuthenticationFilter
        http.addFilterBefore(new JwtFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
