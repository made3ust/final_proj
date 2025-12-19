package com.example.final_proj;

import com.example.final_proj.dto.GenreDto;
import com.example.final_proj.mapper.GenreMapper;
import com.example.final_proj.model.Genre;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class GenreMapperTest {

    @Autowired
    private GenreMapper genreMapper;

    @Test
    void convertEntityToDtoTest() {
        Genre genreEntity = new Genre(1L, "Action", "ACTION");
        GenreDto dto = genreMapper.toDto(genreEntity);

        Assertions.assertNotNull(dto);
        Assertions.assertEquals(genreEntity.getName(), dto.getNameDto());
        Assertions.assertEquals(genreEntity.getCode(), dto.getCodeDto());
    }

    @Test
    void convertDtoToEntityTest() {
        GenreDto dto = new GenreDto();
        dto.setNameDto("Comedy");
        dto.setCodeDto("COMEDY");

        Genre entity = genreMapper.toEntity(dto);

        Assertions.assertNotNull(entity);
        Assertions.assertEquals(dto.getNameDto(), entity.getName());
        Assertions.assertEquals(dto.getCodeDto(), entity.getCode());
    }

    @Test
    void convertListEntityToDtoListTest() {
        List<Genre> genreList = new ArrayList<>();
        genreList.add(new Genre(1L, "Action", "ACTION"));
        genreList.add(new Genre(2L, "Horror", "HORROR"));

        List<GenreDto> dtoList = genreMapper.toDtoList(genreList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertEquals(genreList.size(), dtoList.size());
        Assertions.assertEquals(genreList.get(0).getName(), dtoList.get(0).getNameDto());
    }
}