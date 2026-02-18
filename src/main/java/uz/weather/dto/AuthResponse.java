package uz.weather.dto;

import uz.weather.domain.Role;

public class AuthResponse {
    private Long userId;
    private String username;
    private Role role;
    private String message;

    public AuthResponse(Long userId, String username, Role role, String message) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.message = message;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }

    public String getMessage() {
        return message;
    }
}