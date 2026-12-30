package com.cinebook.service;

import com.cinebook.entity.Movie;
import com.cinebook.repository.MovieRepository;
import com.cinebook.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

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
        existingMovie.setDurationMinutes(updatedMovie.getDurationMinutes());
        existingMovie.setReleaseDate(updatedMovie.getReleaseDate());
        existingMovie.setCertification(updatedMovie.getCertification());
        existingMovie.setPosterUrl(updatedMovie.getPosterUrl());
        existingMovie.setBannerImageUrl(updatedMovie.getBannerImageUrl());

        return movieRepository.save(existingMovie);
    }

    public void deleteMovie(Long id) {

        Movie existingMovie = getMovieById(id);

        movieRepository.delete(existingMovie);
    }
}