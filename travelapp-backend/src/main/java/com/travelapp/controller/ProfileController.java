package com.travelapp.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.travelapp.dto.UpdateProfileRequest;
import com.travelapp.dto.UserProfileResponse;
import com.travelapp.entity.User;
import com.travelapp.repository.UserRepository;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final UserRepository userRepository;

    public ProfileController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping
    public UserProfileResponse getProfile(Authentication auth){

        User user = userRepository
                .findByEmail(auth.getName())
                .orElseThrow();

        return new UserProfileResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }

    @PutMapping
    public UserProfileResponse updateProfile(
            @RequestBody UpdateProfileRequest request,
            Authentication auth){

        User user = userRepository
                .findByEmail(auth.getName())
                .orElseThrow();

        user.setName(request.getName());
        user.setPhone(request.getPhone());

        userRepository.save(user);

        return new UserProfileResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}

