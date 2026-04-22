package org.example.session13spring.dtos;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
