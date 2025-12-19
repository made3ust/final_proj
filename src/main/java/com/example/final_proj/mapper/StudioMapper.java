package com.example.final_proj.mapper;

import com.example.final_proj.dto.StudioDto;
import com.example.final_proj.model.Studio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudioMapper {
    @Mapping(source = "name", target = "nameDto")
    StudioDto toDto(Studio studio);

    @Mapping(source = "nameDto", target = "name")
    Studio toEntity(StudioDto studioDto);

    List<StudioDto> toDtoList(List<Studio> studios);
}