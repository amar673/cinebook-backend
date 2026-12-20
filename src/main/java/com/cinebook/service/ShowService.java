
package com.cinebook.service;

import com.cinebook.dto.ShowRequest;
import com.cinebook.dto.ShowResponse;
import com.cinebook.entity.Movie;
import com.cinebook.entity.Screen;
import com.cinebook.entity.Show;
import com.cinebook.exception.BusinessException;
import com.cinebook.exception.ResourceNotFoundException;
import com.cinebook.repository.MovieRepository;
import com.cinebook.repository.ScreenRepository;
import com.cinebook.repository.ShowRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;

    public ShowService(
            ShowRepository showRepository,
            MovieRepository movieRepository,
            ScreenRepository screenRepository) {

        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.screenRepository = screenRepository;
    }

    @Transactional
    public ShowResponse createShow(ShowRequest request) {

        // Validate show timing
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BusinessException(
                    "End time must be after start time");
        }

        // Check movie exists
        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with id: "
                                        + request.getMovieId()));

        // Check screen exists
        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen not found with id: "
                                        + request.getScreenId()));

        // Check overlapping shows
        if (showRepository.existsOverlappingShow(
                request.getScreenId(),
                request.getShowDate(),
                request.getStartTime(),
                request.getEndTime())) {

            throw new BusinessException(
                    "Another show already exists during this time on the selected screen");
        }

        Show show = new Show();

        show.setMovie(movie);
        show.setScreen(screen);
        show.setShowDate(request.getShowDate());
        show.setStartTime(request.getStartTime());
        show.setEndTime(request.getEndTime());

        Show savedShow = showRepository.save(show);

        return mapToResponse(savedShow);
    }

    @Transactional(readOnly = true)
    public List<ShowResponse> getAllShows() {

        return showRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ShowResponse getShowById(Long id) {

        Show show = showRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show not found with id: " + id));

        return mapToResponse(show);
    }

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

    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsByDate(LocalDate date) {

        return showRepository.findByShowDate(date)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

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
