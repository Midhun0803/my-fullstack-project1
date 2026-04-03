package com.travelapp.config;

import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.*;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())
               
                .cors(org.springframework.security.config.Customizer.withDefaults()) 
                
                .authorizeHttpRequests(auth -> auth

                	    .requestMatchers("/api/auth/**").permitAll()
                	    .requestMatchers("/uploads/**").permitAll()

                	    .requestMatchers(HttpMethod.GET, "/api/listings/**").permitAll()
                	    .requestMatchers(HttpMethod.GET, "/api/reviews/**").permitAll()

                	    .requestMatchers(HttpMethod.POST, "/api/listings/**").hasAnyRole("HOST","ADMIN")
                	    .requestMatchers(HttpMethod.PUT, "/api/listings/**").hasAnyRole("HOST","ADMIN")
                	    .requestMatchers(HttpMethod.DELETE, "/api/listings/**").hasAnyRole("HOST","ADMIN")

                	    .requestMatchers("/api/admin/**").hasRole("ADMIN")
                	    .requestMatchers("/api/host/**").hasRole("HOST")
                	    
                	    .requestMatchers("/api/favorites/**").authenticated()

                	    .anyRequest().authenticated()
                	)
                .sessionManagement(sess ->
                        sess.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }
    
}

