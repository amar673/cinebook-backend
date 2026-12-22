
package com.cinebook.controller;

import com.cinebook.dto.ShowRequest;
import com.cinebook.dto.ShowResponse;
import com.cinebook.service.ShowService;

import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    // CREATE SHOW
    @PostMapping
    public ResponseEntity<ShowResponse> createShow(
            @Valid @RequestBody ShowRequest request) {

        ShowResponse response = showService.createShow(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET ALL SHOWS
    @GetMapping
    public List<ShowResponse> getAllShows() {

        return showService.getAllShows();
    }

    // GET SHOW BY ID
    @GetMapping("/{id}")
    public ShowResponse getShowById(@PathVariable Long id) {

        return showService.getShowById(id);
    }

    // GET SHOWS BY MOVIE
    @GetMapping("/movie/{movieId}")
    public List<ShowResponse> getShowsByMovie(
            @PathVariable Long movieId) {

        return showService.getShowsByMovie(movieId);
    }

    // GET SHOWS BY SCREEN
    @GetMapping("/screen/{screenId}")
    public List<ShowResponse> getShowsByScreen(
            @PathVariable Long screenId) {

        return showService.getShowsByScreen(screenId);
    }

    // GET SHOWS BY DATE
    @GetMapping("/date/{date}")
    public List<ShowResponse> getShowsByDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return showService.getShowsByDate(date);
    }

    // UPDATE SHOW
    @PutMapping("/{id}")
    public ResponseEntity<ShowResponse> updateShow(
            @PathVariable Long id,
            @Valid @RequestBody ShowRequest request) {

        ShowResponse response = showService.updateShow(id, request);

        return ResponseEntity.ok(response);
    }

    // DELETE SHOW
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id) {

        showService.deleteShow(id);

        return ResponseEntity.noContent().build();
    }
}
