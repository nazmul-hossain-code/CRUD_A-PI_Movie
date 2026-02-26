package com.Nazmul.movie_api.service;

import com.Nazmul.movie_api.model.Movie;
import com.Nazmul.movie_api.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository repo;

    public List<Movie> getAll() {
        return repo.findAll();
    }

    public Movie getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Movie not found"));
    }

    public Movie create(Movie movie) {
        return repo.save(movie);
    }

    public Movie update(Long id, Movie movie) {
        Movie existing = getById(id);
        existing.setTitle(movie.getTitle());
        existing.setReleaseYear(movie.getReleaseYear());
        existing.setGenre(movie.getGenre());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}