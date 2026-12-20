
package com.cinebook.service;

import com.cinebook.dto.ScreenRequest;
import com.cinebook.dto.ScreenResponse;
import com.cinebook.entity.Screen;
import com.cinebook.entity.Theatre;
import com.cinebook.repository.ScreenRepository;
import com.cinebook.repository.TheatreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cinebook.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreRepository theatreRepository;

    public ScreenService(
            ScreenRepository screenRepository,
            TheatreRepository theatreRepository) {

        this.screenRepository = screenRepository;
        this.theatreRepository = theatreRepository;
    }

    @Transactional
    public ScreenResponse createScreen(ScreenRequest request) {

        Theatre theatre = theatreRepository.findById(request.getTheatreId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Theatre not found with id: " + request.getTheatreId()));

        Screen screen = new Screen();

        screen.setName(request.getName());
        screen.setScreenType(request.getScreenType());
        screen.setSeatingCapacity(request.getSeatingCapacity());
        screen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(screen);

        return mapToResponse(savedScreen);
    }

    @Transactional(readOnly = true)
    public List<ScreenResponse> getAllScreens() {

        return screenRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ScreenResponse getScreenById(Long id) {

        Screen screen = screenRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Screen not found with id: " + id));

        return mapToResponse(screen);
    }

    @Transactional(readOnly = true)
    public List<ScreenResponse> getScreensByTheatre(Long theatreId) {

        if (!theatreRepository.existsById(theatreId)) {
            throw new ResourceNotFoundException(
                    "Theatre not found with id: " + theatreId);
        }

        return screenRepository.findByTheatreId(theatreId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ScreenResponse mapToResponse(Screen screen) {

        return new ScreenResponse(
                screen.getId(),
                screen.getName(),
                screen.getScreenType(),
                screen.getSeatingCapacity(),
                screen.getTheatre().getId(),
                screen.getTheatre().getName()
        );
    }
}
