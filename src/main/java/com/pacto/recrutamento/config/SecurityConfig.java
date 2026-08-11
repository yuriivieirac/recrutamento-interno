package com.pacto.recrutamento.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // Cadastro e login
                        .requestMatchers(
                                "/api/auth/**",
                                "/api/usuarios"
                        ).permitAll()

                        // Visualizar vagas
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/vagas/**"
                        ).authenticated()

                        // Somente ADMIN altera vagas
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/vagas/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/vagas/**"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/vagas/**"
                        ).hasRole("ADMIN")

                        // Candidaturas
                        .requestMatchers(
                                "/api/candidaturas/**"
                        ).authenticated()

                        .anyRequest().authenticated()
                )

                .httpBasic(basic -> {});

        return http.build();
    }
}