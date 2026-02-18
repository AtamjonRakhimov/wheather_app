package uz.weather.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.weather.domain.User;
import uz.weather.dto.AuthRequest;
import uz.weather.dto.AuthResponse;
import uz.weather.dto.RegisterRequest;
import uz.weather.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        User user = userService.registerUser(
                request.getUsername(),
                request.getPassword(),
                request.getFullName(),
                request.getEmail()
        );
        return ResponseEntity.ok(
                new AuthResponse(user.getId(), user.getUsername(), user.getRole(), "Registered successfully")
        );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        User user = userService.login(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(
                new AuthResponse(user.getId(), user.getUsername(), user.getRole(), "Login successful")
        );
    }
}