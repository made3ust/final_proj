package com.example.final_proj;

import com.example.final_proj.dto.MovieDto;
import com.example.final_proj.service.MovieService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;

@SpringBootTest
public class MovieServiceTest {
    @Autowired
    private MovieService movieService;

    @Test
    void getAllMoviesTest() {
        MovieDto dto = new MovieDto();
        dto.setTitleDto("Test Movie");
        movieService.addMovie(dto);

        List<MovieDto> movies = movieService.getAll();
        Assertions.assertFalse(movies.isEmpty());
    }

    @Test
    void deleteMovieTest() {
        MovieDto dto = new MovieDto();
        dto.setTitleDto("To be deleted");
        MovieDto saved = movieService.addMovie(dto);

        boolean deleted = movieService.delMovie(saved.getId());
        Assertions.assertTrue(deleted);
        Assertions.assertNull(movieService.getById(saved.getId()));
    }
}