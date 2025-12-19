package com.example.final_proj.service;

import com.example.final_proj.dto.MovieDto;
import java.util.List;

public interface MovieService {
    List<MovieDto> getAll();
    MovieDto getById(Long id);
    MovieDto addMovie(MovieDto movieDto);
    MovieDto updMovie(Long id, MovieDto movieDto);
    boolean delMovie(Long id);
}