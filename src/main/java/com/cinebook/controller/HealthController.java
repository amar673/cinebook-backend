package com.cinebook.controller;

import com.cinebook.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/v1/health")
    public ApiResponse healthCheck() {

        return new ApiResponse(
                "CineBook",
                "UP",
                "Backend is running successfully"
        );
    }
}