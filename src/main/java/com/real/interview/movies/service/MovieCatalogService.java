package com.real.interview.movies.service;


import com.real.interview.movies.entity.Movie;
import com.real.interview.movies.repository.MoviesRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class MovieCatalogService {

    private final MoviesRepository moviesRepository;

    public List<Movie> findAllByTitle(String title) {
        if(!StringUtils.hasText(title)) {
            throw new IllegalArgumentException("Title must not be null or blank");
        }

        return moviesRepository.findAllByTitleIgnoreCase(title);
    }

    public List<Movie> findAllByTitleAndYear(String title, Integer year) {
        if(!StringUtils.hasText(title)) {
            throw new IllegalArgumentException("Title must not be null or blank");
        }

        if(year == null){
            throw new IllegalArgumentException("Year must not be null");
        }

        return moviesRepository.findAllByTitleIgnoreCaseAndReleaseYear(title, year);
    }


    public List<Movie> findAllByYear(Integer year) {
        if(year == null){
            throw new IllegalArgumentException("Year must not be null");
        }

        return moviesRepository.findAllByReleaseYear(year);
    }
}
