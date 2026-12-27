
package com.example.user_management.dto;

public record RegisterRequest(
        String username,
        String email,
        String password
) {
}
