package com.example.user_management.dto;

public record AuthResponse(
        String token,
        String username,
        String role
) {
}