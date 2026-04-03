package com.travelapp.service;

import java.time.LocalDateTime;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.travelapp.config.JwtUtil;
import com.travelapp.dto.AuthResponse;
import com.travelapp.dto.LoginRequest;
import com.travelapp.dto.MessageResponse;
import com.travelapp.dto.RegisterRequest;
import com.travelapp.entity.Role;
import com.travelapp.entity.User;
import com.travelapp.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    public String register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

       
        if (request.getRole() == null || request.getRole().isEmpty()) {
            user.setRole(Role.USER); 
        } else if ("ADMIN".equalsIgnoreCase(request.getRole())) {
            throw new RuntimeException("Cannot register as ADMIN"); 
        } else if ("HOST".equalsIgnoreCase(request.getRole())) {
            throw new RuntimeException("Use /api/auth/register-host to create HOST"); 
        } else {
            user.setRole(Role.USER);
        }

        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return "{ \"message\": \"User registered successfully\" }"; // JSON
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

      
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if(user.isBlocked()){
            throw new RuntimeException("Your account has been blocked by admin");
        }

       
        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return new AuthResponse(token);
    }
    

    public String registerHost(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User host = new User();
        host.setName(request.getName());
        host.setEmail(request.getEmail());
        host.setPassword(passwordEncoder.encode(request.getPassword()));
        host.setRole(Role.HOST); 
        host.setCreatedAt(LocalDateTime.now());

        userRepository.save(host);

        return "{ \"message\": \"Host registered successfully\" }";
    }
}

