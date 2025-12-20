package com.example.final_proj.controller;

import com.example.final_proj.dto.GenreDto;
import com.example.final_proj.service.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/genre")
public class GenreApi {
    @Autowired
    private GenreService genreService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(genreService.getAll(), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> addGenre(@RequestBody GenreDto genreDto) {
        genreService.addGenre(genreDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}