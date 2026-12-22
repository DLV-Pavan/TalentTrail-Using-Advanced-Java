package com.talenttrail.ats.dto;

import com.talenttrail.ats.entity.User;

public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String role;
    private String title;
    private String department;
    private String phone;

    public static UserResponse fromEntity(User user) {
        UserResponse dto = new UserResponse();
        dto.id = user.getId();
        dto.name = user.getName();
        dto.email = user.getEmail();
        dto.role = user.getRole();
        dto.title = user.getTitle();
        dto.department = user.getDepartment();
        dto.phone = user.getPhone();
        return dto;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getTitle() { return title; }
    public String getDepartment() { return department; }
    public String getPhone() { return phone; }
}
