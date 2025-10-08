package com.example.CinemaBooking.service;

import com.example.CinemaBooking.model.dto.MovieDto;
import com.example.CinemaBooking.model.entities.Movie;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface MovieService {
    public List<Movie> findAllMovies();
    public Optional<Movie> findMovieByTitle(String title);

    public Movie createMovie(Movie movie);
    public Movie updateMovie (Long id, Movie movie);
    public void deleteMovie(Long id);

    public default Movie toEntity(MovieDto movieDto){
        Movie movie = new Movie();
        movie.setTitle(movieDto.getTitle());
        movie.setRating(movieDto.getRating());
        movie.setReleaseYear(movieDto.getReleaseYear());
        return movie;
    }

    //C U D - Create, Update, Delete
}
