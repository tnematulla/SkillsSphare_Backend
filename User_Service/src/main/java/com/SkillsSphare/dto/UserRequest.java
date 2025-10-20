package com.SkillsSphare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;

    private String avatarUrl;

    private String bio;

    // optional list of skills
    private List<@Size(max = 100) String> skills;

    @NotNull(message = "Role is required")
    private String role; // CLIENT or FREELANCER
}