package com.example.final_proj.mapper;

import com.example.final_proj.dto.GenreDto;
import com.example.final_proj.model.Genre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GenreMapper {
    @Mapping(source = "name", target = "nameDto")
    @Mapping(source = "code", target = "codeDto")
    GenreDto toDto(Genre genre);

    @Mapping(source = "nameDto", target = "name")
    @Mapping(source = "codeDto", target = "code")
    Genre toEntity(GenreDto genreDto);

    List<GenreDto> toDtoList(List<Genre> genres);
}