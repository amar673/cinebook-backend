
package com.cinebook.service;

import com.cinebook.dto.AdminUserResponse;
import com.cinebook.entity.Booking;
import com.cinebook.entity.User;
import com.cinebook.entity.UserRole;
import com.cinebook.repository.UserRepository;
import com.cinebook.exception.AdminAccountModificationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminUserService {

    private final UserRepository userRepository;

    public AdminUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Get all registered users
    @Transactional(readOnly = true)
    public List<AdminUserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Search users by name or email
    @Transactional(readOnly = true)
    public List<AdminUserResponse> searchUsers(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return getAllUsers();
        }

        String search = keyword.trim();

        return userRepository
                .findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        search, search
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get user by ID
    @Transactional(readOnly = true)
    public AdminUserResponse getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with ID: " + userId
                        )
                );

        return mapToResponse(user);
    }

    // Activate customer account
    @Transactional
    public AdminUserResponse activateUser(Long userId) {

        User user = getUserEntity(userId);

        validateCustomerAccount(user);

        user.setActive(true);

        return mapToResponse(userRepository.save(user));
    }

    // Deactivate customer account
    @Transactional
    public AdminUserResponse deactivateUser(Long userId) {

        User user = getUserEntity(userId);

        validateCustomerAccount(user);

        user.setActive(false);

        return mapToResponse(userRepository.save(user));
    }

    private User getUserEntity(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with ID: " + userId
                        )
                );
    }

    private void validateCustomerAccount(User user) {

        if (user.getRole() == UserRole.ADMIN) {
            throw new AdminAccountModificationException(
                    "Administrator accounts cannot be modified here."
            );
        }
    }

    // Convert entity to response DTO
    private AdminUserResponse mapToResponse(User user) {

        return new AdminUserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getRole().name(),
                user.isActive(),
                user.getCreatedAt()
        );
    }
}
