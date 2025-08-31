package com.crio.rentvideo.controller;

import com.crio.rentvideo.dto.request.RegisterRequest;
import com.crio.rentvideo.dto.response.UserResponse;
import com.crio.rentvideo.entity.User;
import com.crio.rentvideo.repository.UserRepository;
import com.crio.rentvideo.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    // Public
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest req) {
        User u = authService.register(req);
        return ResponseEntity.ok(new UserResponse(u.getId(), u.getEmail(), u.getFirstName(), u.getLastName(), u.getRole()));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication auth) {
        if (auth == null) return ResponseEntity.status(401).body("Unauthorized");
        User u = userRepository.findByEmail(auth.getName()).orElseThrow();
        return ResponseEntity.ok(new UserResponse(u.getId(), u.getEmail(), u.getFirstName(), u.getLastName(), u.getRole()));
    }
}

