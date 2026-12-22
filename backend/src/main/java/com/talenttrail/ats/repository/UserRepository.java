package com.talenttrail.ats.repository;

import com.talenttrail.ats.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailIgnoreCase(String email);
    Optional<User> findByEmailIgnoreCaseAndPassword(String email, String password);
    boolean existsByEmailIgnoreCase(String email);
    List<User> findByRoleIgnoreCase(String role);
}
