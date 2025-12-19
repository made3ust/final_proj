package com.example.final_proj.service.Impl;

import com.example.final_proj.dto.MovieDto;
import com.example.final_proj.mapper.MovieMapper;
import com.example.final_proj.model.Movie;
import com.example.final_proj.repository.MovieRepository;
import com.example.final_proj.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    @Override
    public List<MovieDto> getAll() {
        return movieMapper.toDtoList(movieRepository.findAll());
    }

    @Override
    public MovieDto getById(Long id) {
        return movieMapper.toDto(movieRepository.findById(id).orElse(null));
    }

    @Override
    public MovieDto addMovie(MovieDto movieDto) {
        Movie movie = movieMapper.toEntity(movieDto);
        Movie savedMovie = movieRepository.save(movie);
        return movieMapper.toDto(savedMovie);
    }

    @Override
    public MovieDto updMovie(Long id, MovieDto movieDto) {
        Movie movie = movieRepository.findById(id).orElse(null);
        if (movie != null) {
            Movie movieEntity = movieMapper.toEntity(movieDto);
            movie.setTitle(movieDto.getTitleDto());
            movie.setDescription(movieDto.getDescriptionDto());
            movie.setDuration(movieDto.getDurationDto());
            movie.setStudio(movieEntity.getStudio());
            movie.setGenres(movieEntity.getGenres());

            movieRepository.save(movie);
        }
        return movieDto;
    }

    @Override
    public boolean delMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            return false;
        }
        movieRepository.deleteById(id);
        return true;
    }
}