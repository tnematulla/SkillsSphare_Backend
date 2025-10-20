package com.SkillsSphare.controller;

import com.SkillsSphare.dto.AuthResponse;
import com.SkillsSphare.dto.LoginRequest;
import com.SkillsSphare.dto.RegisterRequest;
import com.SkillsSphare.security.JwtUtil;
import com.SkillsSphare.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;
    @GetMapping("/validate-token")
    public boolean validateToken(@RequestParam String token) {
        return jwtUtil.isTokenValid (token);
    }


    @PostMapping("/validate-basic")
    public boolean validateBasic(@RequestBody Map<String, String> creds) {
        String username = creds.get("username");
        String password = creds.get("password");
        return authService.validateBasicAuth(username, password);
    }



    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req) {
        AuthResponse res = authService.register(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        AuthResponse res = authService.login(req);
        return ResponseEntity.ok(res);
    }
}
