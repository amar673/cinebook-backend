
package com.cinebook.service;

import com.cinebook.dto.ShowRequest;
import com.cinebook.dto.ShowResponse;
import com.cinebook.entity.Movie;
import com.cinebook.entity.Screen;
import com.cinebook.entity.Show;
import com.cinebook.exception.BusinessException;
import com.cinebook.exception.ResourceNotFoundException;
import com.cinebook.repository.BookingRepository;
import com.cinebook.repository.MovieRepository;
import com.cinebook.repository.ScreenRepository;
import com.cinebook.repository.ShowRepository;
import com.cinebook.repository.ShowSeatRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final ShowSeatService showSeatService;
    private final ShowSeatRepository showSeatRepository;
    private final BookingRepository bookingRepository;

    public ShowService(
            ShowRepository showRepository,
            MovieRepository movieRepository,
            ScreenRepository screenRepository,
            ShowSeatService showSeatService,
            ShowSeatRepository showSeatRepository,
            BookingRepository bookingRepository) {

        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.screenRepository = screenRepository;
        this.showSeatService = showSeatService;
        this.showSeatRepository = showSeatRepository;
        this.bookingRepository = bookingRepository;
    }

    // CREATE SHOW
    @Transactional
    public ShowResponse createShow(ShowRequest request) {

        validateShowTiming(request);

        Movie movie = getMovie(request.getMovieId());
        Screen screen = getScreen(request.getScreenId());

        checkOverlappingShow(
                screen.getId(),
                request.getShowDate(),
                request.getStartTime(),
                request.getEndTime()
        );

        Show show = new Show();

        show.setMovie(movie);
        show.setScreen(screen);
        show.setShowDate(request.getShowDate());
        show.setStartTime(request.getStartTime());
        show.setEndTime(request.getEndTime());

        Show savedShow = showRepository.save(show);

        // Automatically generate seats for this show.
        showSeatService.generateShowSeats(savedShow.getId());

        return mapToResponse(savedShow);
    }

    // GET ALL SHOWS
    @Transactional(readOnly = true)
    public List<ShowResponse> getAllShows() {

        return showRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET SHOW BY ID
    @Transactional(readOnly = true)
    public ShowResponse getShowById(Long id) {

        Show show = getShow(id);

        return mapToResponse(show);
    }

    // GET SHOWS BY MOVIE
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByMovie(Long movieId) {

        if (!movieRepository.existsById(movieId)) {
            throw new ResourceNotFoundException(
                    "Movie not found with id: " + movieId);
        }

        return showRepository.findByMovieId(movieId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET SHOWS BY SCREEN
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByScreen(Long screenId) {

        if (!screenRepository.existsById(screenId)) {
            throw new ResourceNotFoundException(
                    "Screen not found with id: " + screenId);
        }

        return showRepository.findByScreenId(screenId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET SHOWS BY DATE
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByDate(LocalDate date) {

        return showRepository.findByShowDate(date)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // UPDATE SHOW
    @Transactional
    public ShowResponse updateShow(Long id, ShowRequest request) {

        Show existingShow = getShow(id);

        // Do not modify a show that already has bookings.
        if (bookingRepository.existsByShowId(id)) {
            throw new BusinessException(
                    "This show cannot be updated because bookings already exist.");
        }

        validateShowTiming(request);

        Movie movie = getMovie(request.getMovieId());
        Screen screen = getScreen(request.getScreenId());

        // Exclude the current show when checking overlapping timings.
        boolean overlapping = showRepository.existsOverlappingShowExcludingId(
                screen.getId(),
                request.getShowDate(),
                request.getStartTime(),
                request.getEndTime(),
                id
        );

        if (overlapping) {
            throw new BusinessException(
                    "Another show already exists during this time on the selected screen.");
        }

        boolean screenChanged =
                !existingShow.getScreen().getId().equals(screen.getId());

        // Remove old generated seats if the screen changes.
        if (screenChanged) {
            showSeatRepository.deleteByShowId(id);
        }

        existingShow.setMovie(movie);
        existingShow.setScreen(screen);
        existingShow.setShowDate(request.getShowDate());
        existingShow.setStartTime(request.getStartTime());
        existingShow.setEndTime(request.getEndTime());

        Show updatedShow = showRepository.save(existingShow);

        // Generate seats for the new screen.
        if (screenChanged) {
            showSeatService.generateShowSeats(id);
        }

        return mapToResponse(updatedShow);
    }

    // DELETE SHOW
    @Transactional
    public void deleteShow(Long id) {

        Show show = getShow(id);

        // Preserve booking history.
        if (bookingRepository.existsByShowId(id)) {
            throw new BusinessException(
                    "This show cannot be deleted because bookings already exist.");
        }

        // Delete generated seats first.
        showSeatRepository.deleteByShowId(id);

        showRepository.delete(show);
    }

    // VALIDATE SHOW TIMING
    private void validateShowTiming(ShowRequest request) {

        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BusinessException(
                    "End time must be after start time.");
        }
    }

    // CHECK OVERLAPPING SHOWS
    private void checkOverlappingShow(
            Long screenId,
            LocalDate showDate,
            java.time.LocalTime startTime,
            java.time.LocalTime endTime) {

        if (showRepository.existsOverlappingShow(
                screenId,
                showDate,
                startTime,
                endTime)) {

            throw new BusinessException(
                    "Another show already exists during this time on the selected screen.");
        }
    }

    // FIND MOVIE
    private Movie getMovie(Long movieId) {

        return movieRepository.findById(movieId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with id: " + movieId));
    }

    // FIND SCREEN
    private Screen getScreen(Long screenId) {

        return screenRepository.findById(screenId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen not found with id: " + screenId));
    }

    // FIND SHOW
    private Show getShow(Long id) {

        return showRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show not found with id: " + id));
    }

    // CONVERT ENTITY TO RESPONSE
    private ShowResponse mapToResponse(Show show) {

        return new ShowResponse(
                show.getId(),
                show.getMovie().getId(),
                show.getMovie().getTitle(),
                show.getScreen().getId(),
                show.getScreen().getName(),
                show.getShowDate(),
                show.getStartTime(),
                show.getEndTime()
        );
    }
}
