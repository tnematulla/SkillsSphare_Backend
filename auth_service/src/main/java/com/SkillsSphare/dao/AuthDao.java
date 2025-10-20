package com.SkillsSphare.dao;

import com.SkillsSphare.model.UserCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface AuthDao extends JpaRepository<UserCredential,Long> {
    Optional<UserCredential> findByEmail(String email);
    boolean existsByEmail(String email);
}
