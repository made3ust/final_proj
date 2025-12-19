package com.example.final_proj.mapper;

import com.example.final_proj.dto.MovieDto;
import com.example.final_proj.model.Movie;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {GenreMapper.class, StudioMapper.class})
public interface MovieMapper {
    @Mapping(source = "title", target = "titleDto")
    @Mapping(source = "description", target = "descriptionDto")
    @Mapping(source = "duration", target = "durationDto")
    MovieDto toDto(Movie movie);

    @Mapping(source = "titleDto", target = "title")
    @Mapping(source = "descriptionDto", target = "description")
    @Mapping(source = "durationDto", target = "duration")
    Movie toEntity(MovieDto movieDto);

    List<MovieDto> toDtoList(List<Movie> movies);
}