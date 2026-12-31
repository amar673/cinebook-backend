package com.cinebook.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/session")
public class SessionController {

    @GetMapping("/validate")
    public Map<String, String> validateSession() {
        return Map.of(
                "status", "VALID",
                "message", "Session is active"
        );
    }
}