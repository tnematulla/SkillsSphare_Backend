package com.SkillsSphare.service;

import com.SkillsSphare.dto.AuthResponse;
import com.SkillsSphare.dto.LoginRequest;
import com.SkillsSphare.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    boolean validateBasicAuth(String username, String password);

}
