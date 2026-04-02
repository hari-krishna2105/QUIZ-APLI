package com.quizapp.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private boolean admin; // Optional field to register as admin
}
