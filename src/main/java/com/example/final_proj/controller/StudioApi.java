package com.example.final_proj.controller;

import com.example.final_proj.dto.StudioDto;
import com.example.final_proj.service.StudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/studio")
public class StudioApi {
    @Autowired
    private StudioService studioService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(studioService.getAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addStudio(@RequestBody StudioDto studioDto) {
        studioService.addStudio(studioDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}