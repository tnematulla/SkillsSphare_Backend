package com.SkillsSphare.dto;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {
    private String accessToken;
    private String tokenType; // "Bearer"
    private Instant expiresAt;
    private String role;
    private Long userId;
}