package com.crio.rentvideo.service;

import com.crio.rentvideo.dto.request.RegisterRequest;
import com.crio.rentvideo.entity.User;
import com.crio.rentvideo.entity.enums.Role;
import com.crio.rentvideo.exception.BadRequestException;
import com.crio.rentvideo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public AuthService(UserRepository userRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    @Transactional
    public User register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already in use");
        }
        String hash = encoder.encode(req.getPassword());
        User u = new User(
                req.getEmail(),
                hash,
                req.getFirstName(),
                req.getLastName(),
                req.getRole() == null ? Role.CUSTOMER : req.getRole()
        );
        return userRepository.save(u);
    }
}
