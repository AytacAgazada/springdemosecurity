package com.example.springdemosecurity.auth;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
