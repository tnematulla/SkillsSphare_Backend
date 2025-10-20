package com.SkillsSphare.service.impl;

import com.SkillsSphare.dao.UserDao;
import com.SkillsSphare.dto.UserFilterRequest;
import com.SkillsSphare.dto.UserRequest;
import com.SkillsSphare.dto.UserResponse;
import com.SkillsSphare.enums.Role;
import com.SkillsSphare.exception.ResourceNotFoundException;
import com.SkillsSphare.mapper.UserMapper;
import com.SkillsSphare.model.User;
import com.SkillsSphare.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserDao userDao;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserRequest req) {
        if (userDao.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
        User user = userMapper.toEntity(req);
        User saved = userDao.save(user);
        return userMapper.toResponse(saved);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User u = userDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return userMapper.toResponse(u);
    }

    @Override
    @Transactional
    public UserResponse updateUser(Long id, UserRequest req) {
        User existing = userDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        existing.setName(req.getName());
        existing.setAvatarUrl(req.getAvatarUrl());
        existing.setBio(req.getBio());
        if (req.getSkills() != null) existing.setSkillList(req.getSkills());
        if (req.getRole() != null) existing.setRole(Role.valueOf(req.getRole()));
        // email update optional (could check uniqueness)
        User updated = userDao.save(existing);
        return userMapper.toResponse(updated);
    }

    @Override
    public void deleteUser(Long id) {
        User u = userDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        u.setActive(false);
        userDao.save(u);
    }

    @Override
    public Page<UserResponse> searchUsers(UserFilterRequest filter) {
        Pageable pageable = PageRequest.of(
                filter.getPage(),
                filter.getSize(),
                Sort.by(Sort.Direction.fromString(
                                filter.getSortDir() != null ? filter.getSortDir() : "desc"),
                        filter.getSortBy() != null ? filter.getSortBy() : "createdAt")
        );

        Specification<User> spec = (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (filter.getRole() != null) {
                try {
                    predicates.getExpressions().add(cb.equal(root.get("role"), Role.valueOf(filter.getRole())));
                } catch (IllegalArgumentException ignored) { }
            }
            if (filter.getName() != null) {
                predicates.getExpressions().add(cb.like(cb.lower(root.get("name")), "%" + filter.getName().toLowerCase() + "%"));
            }
            if (filter.getSkill() != null) {
                predicates.getExpressions().add(cb.like(cb.lower(root.get("skills")), "%" + filter.getSkill().toLowerCase() + "%"));
            }
            predicates.getExpressions().add(cb.equal(root.get("isActive"), true));

            return predicates;
        };

        return userDao.findAll(spec, pageable).map(userMapper::toResponse);
    }

    @Override
    public List<UserResponse> listFreelancers() {
        List<User> users = userDao.findAll((root, query, cb) -> cb.and(
                cb.equal(root.get("role"), Role.FREELANCER),
                cb.equal(root.get("isActive"), true)
        ));
        return users.stream().map(userMapper::toResponse).toList();
    }
}
