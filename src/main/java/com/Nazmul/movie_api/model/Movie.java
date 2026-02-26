package com.Nazmul.movie_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "title is required")
    private String title;

    @Min(value = 1888, message = "releaseYear must be valid")
    private int releaseYear;

    @NotBlank(message = "genre is required")
    private String genre;
}