package com.real.interview.movies.controller;

import com.real.interview.movies.service.MovieCatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RequiredArgsConstructor
@RequestMapping("/movies/catalog")
@RestController("movieCatalogController")
public class MovieCatalogController {

    private final MovieCatalogService service;

    @GetMapping(params = {"title"})
    public ResponseEntity findByTitle(@RequestParam("title") String title) {
        try {
            var movies = service.findAllByTitle(title);
            return ResponseEntity.ok(movies);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping(params = {"title","year"})
    public ResponseEntity findByTitleAndYear(@RequestParam("title") String title,
                                             @RequestParam("year") Integer year) {
        try {
            var movies = service.findAllByTitle(title);
            return ResponseEntity.ok(movies);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }


    @GetMapping(params = {"year"})
    public ResponseEntity findByYear(@RequestParam("year") Integer year) {
        try {
            var movies = service.findAllByYear(year);
            return ResponseEntity.ok(movies);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
