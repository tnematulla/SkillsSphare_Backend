package com.SkillsSphare.mapper;

import com.SkillsSphare.enums.Role;
import com.SkillsSphare.model.User;
import com.SkillsSphare.dto.UserRequest;
import com.SkillsSphare.dto.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequest req) {
        User user = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .avatarUrl(req.getAvatarUrl())
                .bio(req.getBio())
                .role(req.getRole() != null ? Role.valueOf(req.getRole()) : null)
                .build();
        if (req.getSkills() != null) {
            user.setSkillList(req.getSkills());
        }
        return user;
    }

    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .avatarUrl(user.getAvatarUrl())
                .bio(user.getBio())
                .skills(user.getSkillList())
                .role(user.getRole() != null ? user.getRole().name() : null)
                .isActive(user.isActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
