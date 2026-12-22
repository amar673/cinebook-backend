
package com.cinebook.controller;

import com.cinebook.dto.AdminUserResponse;
import com.cinebook.service.AdminUserService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/users")
public class AdminUserController {

    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    // Get all users
    @GetMapping
    public List<AdminUserResponse> getAllUsers() {
        return adminUserService.getAllUsers();
    }

    // Search users by name or email
    @GetMapping("/search")
    public List<AdminUserResponse> searchUsers(
            @RequestParam String keyword) {

        return adminUserService.searchUsers(keyword);
    }

    // Get user by ID
    @GetMapping("/{userId}")
    public AdminUserResponse getUserById(
            @PathVariable Long userId) {

        return adminUserService.getUserById(userId);
    }

    // Activate customer account
    @PatchMapping("/{userId}/activate")
    public AdminUserResponse activateUser(
            @PathVariable Long userId) {

        return adminUserService.activateUser(userId);
    }

    // Deactivate customer account
    @PatchMapping("/{userId}/deactivate")
    public AdminUserResponse deactivateUser(
            @PathVariable Long userId) {

        return adminUserService.deactivateUser(userId);
    }
}
