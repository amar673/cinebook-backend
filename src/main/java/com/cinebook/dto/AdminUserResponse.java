
package com.cinebook.dto;

import java.time.LocalDateTime;

public class AdminUserResponse {

    private Long userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String role;
    private boolean active;
    private LocalDateTime createdAt;

    public AdminUserResponse(
            Long userId,
            String fullName,
            String email,
            String phoneNumber,
            String role,
            boolean active,
            LocalDateTime createdAt
    ) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.active = active;
        this.createdAt = createdAt;
    }

    public Long getUserId() {
        return userId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
