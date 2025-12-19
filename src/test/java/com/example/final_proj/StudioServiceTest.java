package com.example.final_proj;

import com.example.final_proj.dto.StudioDto;
import com.example.final_proj.service.StudioService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class StudioServiceTest {
    @Autowired
    private StudioService studioService;

    @Test
    void addStudioTest() {
        StudioDto dto = new StudioDto();
        dto.setNameDto("Paramount");

        StudioDto created = studioService.addStudio(dto);

        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals("Paramount", created.getNameDto());

        StudioDto found = studioService.getById(created.getId());
        Assertions.assertEquals(created.getId(), found.getId());
    }
}