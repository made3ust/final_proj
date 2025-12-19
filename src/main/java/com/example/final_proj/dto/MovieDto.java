package com.example.final_proj.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor @AllArgsConstructor
public class MovieDto {
    private Long id;
    private String titleDto;
    private String descriptionDto;
    private int durationDto;

    private StudioDto studio;
    private List<GenreDto> genres;
}