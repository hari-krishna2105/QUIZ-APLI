package com.quizapp.dto;

import lombok.Data;
import com.quizapp.model.Role;

@Data
public class AuthResponse {
    private String token;
    private Long id;
    private String name;
    private String email;
    private Role role;
}
