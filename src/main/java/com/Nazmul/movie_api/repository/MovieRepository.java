package com.Nazmul.movie_api.repository;

import com.Nazmul.movie_api.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {}