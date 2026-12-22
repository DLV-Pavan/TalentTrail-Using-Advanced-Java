package com.talenttrail.ats.service;

import com.talenttrail.ats.dto.LoginRequest;
import com.talenttrail.ats.dto.RegisterRequest;
import com.talenttrail.ats.dto.UserResponse;
import com.talenttrail.ats.entity.User;
import com.talenttrail.ats.exception.DuplicateResourceException;
import com.talenttrail.ats.exception.InvalidCredentialsException;
import com.talenttrail.ats.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse login(LoginRequest request) {
        User user = userRepository
                .findByEmailIgnoreCaseAndPassword(request.getEmail().trim(), request.getPassword())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password credentials"));
        return UserResponse.fromEntity(user);
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {
        String email = request.getEmail().trim();
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateResourceException("An account with this email address already exists");
        }

        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setPassword(request.getPassword());
        user.setRole("candidate");
        user.setTitle(request.getTitle());
        user.setPhone(request.getPhone());

        User saved = userRepository.save(user);
        return UserResponse.fromEntity(saved);
    }

    public List<UserResponse> getInterviewers() {
        return userRepository.findByRoleIgnoreCase("interviewer").stream()
                .map(UserResponse::fromEntity)
                .toList();
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserResponse::fromEntity)
                .toList();
    }
}
