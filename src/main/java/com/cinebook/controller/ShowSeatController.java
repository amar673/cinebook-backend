
package com.cinebook.controller;

import com.cinebook.dto.ShowSeatRequest;
import com.cinebook.dto.ShowSeatResponse;
import com.cinebook.service.ShowSeatService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/show-seats")
public class ShowSeatController {

    private final ShowSeatService showSeatService;

    public ShowSeatController(ShowSeatService showSeatService) {
        this.showSeatService = showSeatService;
    }

    @PostMapping("/generate")
    public List<ShowSeatResponse> generateShowSeats(
            @Valid @RequestBody ShowSeatRequest request) {

        return showSeatService.generateShowSeats(
                request.getShowId()
        );
    }

    @GetMapping("/show/{showId}")
    public List<ShowSeatResponse> getShowSeats(
            @PathVariable Long showId) {

        return showSeatService.getShowSeats(showId);
    }
}
