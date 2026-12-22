package com.talenttrail.ats.controller;

import com.talenttrail.ats.dto.UserResponse;
import com.talenttrail.ats.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers(@RequestParam(required = false) String role) {
        if ("interviewer".equalsIgnoreCase(role)) {
            return ResponseEntity.ok(userService.getInterviewers());
        }
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/interviewers")
    public ResponseEntity<List<UserResponse>> getInterviewers() {
        return ResponseEntity.ok(userService.getInterviewers());
    }
}
