package com.example.final_proj.service;

import com.example.final_proj.dto.GenreDto;
import java.util.List;

public interface GenreService {
    List<GenreDto> getAll();
    GenreDto addGenre(GenreDto genreDto);
    GenreDto getById(Long id);



}