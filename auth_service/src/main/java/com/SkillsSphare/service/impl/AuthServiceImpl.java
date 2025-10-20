package com.SkillsSphare.service.impl;

import com.SkillsSphare.dao.AuthDao;
import com.SkillsSphare.dto.AuthResponse;
import com.SkillsSphare.dto.LoginRequest;
import com.SkillsSphare.dto.RegisterRequest;
import com.SkillsSphare.enm.Role;
import com.SkillsSphare.exception.ResourceNotFoundException;
import com.SkillsSphare.model.UserCredential;
import com.SkillsSphare.security.JwtUtil;
import com.SkillsSphare.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService, UserDetailsService {

    private final AuthDao authDao;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    @Override
    public AuthResponse register(RegisterRequest request) {
        String email = request.getEmail().toLowerCase();

        if (authDao.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered");
        }

        UserCredential user = UserCredential.builder()
                .email(email)
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(Role.valueOf(request.getRole().toUpperCase()))
                .enabled(true)
                .build();

        UserCredential saved = authDao.save(user);

        String token = jwtUtil.generateToken(
                saved.getId(),
                saved.getRole().name(),
                saved.getEmail()
        );

        return AuthResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .expiresAt(jwtUtil.getExpiration(token).toInstant())
                .role(saved.getRole().name())
                .userId(saved.getId())
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        String email = request.getEmail().toLowerCase();

        UserCredential user = authDao.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user.getId(),
                user.getRole().name(),
                user.getEmail()
        );

        return AuthResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .expiresAt(jwtUtil.getExpiration(token).toInstant())
                .role(user.getRole().name())
                .userId(user.getId())
                .build();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return (UserDetails) authDao.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));
    }

    @Override
    public boolean validateBasicAuth(String username, String password) {
        String email = username.toLowerCase();
        UserCredential user = authDao.findByEmail(email).orElse(null);
        if (user == null) {
            return false;
        }
        return passwordEncoder.matches(password, user.getPasswordHash());
    }
}
