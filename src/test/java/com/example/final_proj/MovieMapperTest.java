package com.example.final_proj;

import com.example.final_proj.dto.MovieDto;
import com.example.final_proj.mapper.MovieMapper;
import com.example.final_proj.model.Movie;
import com.example.final_proj.model.Studio;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.ArrayList;

@SpringBootTest
public class MovieMapperTest {
    @Autowired
    private MovieMapper movieMapper;

    @Test
    void convertEntityToDtoTest() {
        Studio studio = new Studio(1L, "Universal");
        Movie movie = new Movie(1L, "Oppenheimer", "Biopic", 180, studio, new ArrayList<>());

        MovieDto dto = movieMapper.toDto(movie);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(movie.getTitle(), dto.getTitleDto());
        Assertions.assertEquals(movie.getDuration(), dto.getDurationDto());
    }
}