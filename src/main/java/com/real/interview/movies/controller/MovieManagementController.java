package com.real.interview.movies.controller;

import com.real.interview.movies.entity.Movie;
import com.real.interview.movies.model.CreateMovieRequest;
import com.real.interview.movies.model.UpdateMovieRequest;
import com.real.interview.movies.service.MovieManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RequiredArgsConstructor
@RequestMapping("/movies")
@RestController
public class MovieManagementController {

    private final MovieManagementService service;

    @PostMapping
    public ResponseEntity create(@Valid @RequestBody CreateMovieRequest request ){
        try {
            Movie created = service.create(request);
            return ResponseEntity.ok(created);
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    @GetMapping("/{id}")
    public ResponseEntity create(@PathVariable("id") String id){
        try {
            Movie created = service.findById(id);
            return ResponseEntity.ok(created);
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity updateMovie(
            @PathVariable("id") String id,
            @RequestBody UpdateMovieRequest request ){
        try {
            Movie created = service.update(id, request);
            return ResponseEntity.ok(created);
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteMovie(@PathVariable("id") String id){
        try {
            service.delete(id);
            return ResponseEntity.status(HttpStatus.OK).build();
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }
}
