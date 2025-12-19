package com.example.final_proj.service.Impl;

import com.example.final_proj.dto.StudioDto;
import com.example.final_proj.mapper.StudioMapper;
import com.example.final_proj.repository.StudioRepository;
import com.example.final_proj.service.StudioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudioServiceImpl implements StudioService {
    private final StudioRepository studioRepository;
    private final StudioMapper studioMapper;

    @Override
    public List<StudioDto> getAll() {
        return studioMapper.toDtoList(studioRepository.findAll());
    }

    @Override
    public StudioDto addStudio(StudioDto studioDto) {
        return studioMapper.toDto(studioRepository.save(studioMapper.toEntity(studioDto)));
    }

    @Override
    public StudioDto getById(Long id) {
        return studioMapper.toDto(studioRepository.findById(id).orElse(null));
    }
}