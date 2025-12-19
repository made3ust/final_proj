package com.example.final_proj;

import com.example.final_proj.dto.GenreDto;
import com.example.final_proj.service.GenreService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class GenreServiceTest {

    @Autowired
    private GenreService genreService;

    @Test
    void addGenreTest() {
        GenreDto genreDto = new GenreDto();
        genreDto.setNameDto("Sci-Fi");
        genreDto.setCodeDto("SCIFI");

        GenreDto createdGenre = genreService.addGenre(genreDto);

        Assertions.assertNotNull(createdGenre);
        Assertions.assertNotNull(createdGenre.getId());
        Assertions.assertEquals("Sci-Fi", createdGenre.getNameDto());

        GenreDto foundGenre = genreService.getById(createdGenre.getId());
        Assertions.assertNotNull(foundGenre);
        Assertions.assertEquals(createdGenre.getId(), foundGenre.getId());
    }

    @Test
    void getAllGenresTest() {
        GenreDto dto = new GenreDto();
        dto.setNameDto("Documentary");
        dto.setCodeDto("DOC");
        genreService.addGenre(dto);

        List<GenreDto> list = genreService.getAll();

        Assertions.assertNotNull(list);
        Assertions.assertTrue(list.size() > 0);

        for (GenreDto g : list) {
            Assertions.assertNotNull(g.getNameDto());
            Assertions.assertNotNull(g.getCodeDto());
        }
    }

    @Test
    void getByIdNotFoundTest() {
        GenreDto result = genreService.getById(-1L);
        Assertions.assertNull(result);
    }
}