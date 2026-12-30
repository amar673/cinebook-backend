
package com.cinebook.service;

import com.cinebook.entity.Movie;
import com.cinebook.entity.MovieCredit;
import com.cinebook.repository.MovieRepository;
import com.cinebook.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Transactional
    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Transactional(readOnly = true)
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Movie not found with id: " + id));
    }

    @Transactional
    public Movie updateMovie(Long id, Movie updatedMovie) {

        Movie existingMovie = getMovieById(id);

        existingMovie.setTitle(updatedMovie.getTitle());
        existingMovie.setDescription(updatedMovie.getDescription());
        existingMovie.setLanguage(updatedMovie.getLanguage());
        existingMovie.setGenre(updatedMovie.getGenre());
        existingMovie.setDurationMinutes(
                updatedMovie.getDurationMinutes());
        existingMovie.setReleaseDate(updatedMovie.getReleaseDate());
        existingMovie.setCertification(updatedMovie.getCertification());
        existingMovie.setPosterUrl(updatedMovie.getPosterUrl());
        existingMovie.setBannerImageUrl(
                updatedMovie.getBannerImageUrl());

        // Update cast and crew without replacing Hibernate's collection.
        existingMovie.getCastAndCrew().clear();

        if (updatedMovie.getCastAndCrew() != null) {
            existingMovie.getCastAndCrew().addAll(
                    new ArrayList<>(updatedMovie.getCastAndCrew())
            );
        }

        return movieRepository.save(existingMovie);
    }

    @Transactional
    public void deleteMovie(Long id) {

        Movie existingMovie = getMovieById(id);

        movieRepository.delete(existingMovie);
    }
}
