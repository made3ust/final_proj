package com.example.final_proj.service;

import com.example.final_proj.dto.StudioDto;
import java.util.List;

public interface StudioService {
    List<StudioDto> getAll();
    StudioDto addStudio(StudioDto studioDto);
    StudioDto getById(Long id);
}