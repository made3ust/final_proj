package com.example.final_proj.service.Impl;

import com.example.final_proj.dto.GenreDto;
import com.example.final_proj.mapper.GenreMapper;
import com.example.final_proj.repository.GenreRepository;
import com.example.final_proj.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {
    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    @Override
    public List<GenreDto> getAll() {
        return genreMapper.toDtoList(genreRepository.findAll());
    }

    @Override
    public GenreDto addGenre(GenreDto genreDto) {
        return genreMapper.toDto(genreRepository.save(genreMapper.toEntity(genreDto)));
    }

    @Override
    public GenreDto getById(Long id) {
        return genreMapper.toDto(genreRepository.findById(id).orElse(null));
    }
}