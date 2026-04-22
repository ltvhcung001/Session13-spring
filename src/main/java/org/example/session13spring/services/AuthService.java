package org.example.session13spring.services;

import org.example.session13spring.dtos.RegisterRequest;
import org.example.session13spring.entities.User;

public interface AuthService {
    User register(RegisterRequest request);
}
