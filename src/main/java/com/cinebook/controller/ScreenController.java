
package com.cinebook.controller;

import com.cinebook.dto.ScreenRequest;
import com.cinebook.dto.ScreenResponse;
import com.cinebook.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/screens")
public class ScreenController {

    private final ScreenService screenService;

    public ScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    @PostMapping
    public ResponseEntity<ScreenResponse> createScreen(
            @Valid @RequestBody ScreenRequest request) {

        ScreenResponse response = screenService.createScreen(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public List<ScreenResponse> getAllScreens() {
        return screenService.getAllScreens();
    }

    @GetMapping("/{id}")
    public ScreenResponse getScreenById(@PathVariable Long id) {
        return screenService.getScreenById(id);
    }

    @GetMapping("/theatre/{theatreId}")
    public List<ScreenResponse> getScreensByTheatre(
            @PathVariable Long theatreId) {

        return screenService.getScreensByTheatre(theatreId);
    }
}
