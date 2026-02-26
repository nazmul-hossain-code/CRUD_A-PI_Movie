package com.Nazmul.movie_api.config;

import com.Nazmul.movie_api.model.Movie;
import com.Nazmul.movie_api.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class CsvDataLoader implements CommandLineRunner {

    private final MovieRepository repo;

    @Override
    public void run(String... args) throws Exception {

        // Always try loading; if already loaded, skip
        if (repo.count() > 0) {
            System.out.println("ℹ️ Movies already exist. Skipping CSV load.");
            return;
        }

        ClassPathResource resource = new ClassPathResource("movies.csv");
        System.out.println("📦 Loading CSV from: " + resource.getFilename());

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

            String line;
            boolean firstLine = true;
            int inserted = 0;

            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } // skip header
                if (line.trim().isEmpty()) continue;

                // safer split: ONLY 3 columns max
                String[] parts = line.split(",", 3);
                if (parts.length < 3) continue;

                String title = parts[0].trim();
                int year = Integer.parseInt(parts[1].trim());
                String genre = parts[2].trim();

                repo.save(new Movie(null, title, year, genre));
                inserted++;
            }

            System.out.println("✅ Loaded " + inserted + " movies from CSV!");
        }
    }
}