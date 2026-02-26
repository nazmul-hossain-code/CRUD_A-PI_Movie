package com.Nazmul.movie_api.controller;

import com.Nazmul.movie_api.model.Movie;
import com.Nazmul.movie_api.service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService service;

    @GetMapping
    public List<Movie> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Movie one(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Movie create(@Valid @RequestBody Movie movie) {
        return service.create(movie);
    }

    @PutMapping("/{id}")
    public Movie update(@PathVariable Long id, @Valid @RequestBody Movie movie) {
        return service.update(id, movie);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}