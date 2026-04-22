package org.example.session13spring.services.impl;

import lombok.RequiredArgsConstructor;
import org.example.session13spring.dtos.RegisterRequest;
import org.example.session13spring.entities.User;
import org.example.session13spring.repositories.UserRepository;
import org.example.session13spring.services.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username đã tồn tại!");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .role("ROLE_USER")
                .enabled(true)
                .build();

        return userRepository.save(user);
    }
}
