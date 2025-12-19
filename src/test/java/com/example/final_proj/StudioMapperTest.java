package com.example.final_proj;

import com.example.final_proj.dto.StudioDto;
import com.example.final_proj.mapper.StudioMapper;
import com.example.final_proj.model.Studio;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudioMapperTest {
    @Autowired
    private StudioMapper studioMapper;

    @Test
    void convertEntityToDtoTest() {
        Studio studio = new Studio(1L, "Warner Bros.");
        StudioDto dto = studioMapper.toDto(studio);
        Assertions.assertNotNull(dto);
        Assertions.assertEquals(studio.getName(), dto.getNameDto());
    }
}