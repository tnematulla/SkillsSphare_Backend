package com.SkillsSphare.service;

import com.SkillsSphare.dto.UserFilterRequest;
import com.SkillsSphare.dto.UserRequest;
import com.SkillsSphare.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest req);
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UserRequest req);
    void deleteUser(Long id);
    Page<UserResponse> searchUsers(UserFilterRequest filter);
    List<UserResponse> listFreelancers(); // helper to get freelancers
}
