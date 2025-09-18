package com.real.interview.movies.service;

import com.real.interview.movies.entity.Movie;
import com.real.interview.movies.model.CreateMovieRequest;
import com.real.interview.movies.model.UpdateMovieRequest;
import com.real.interview.movies.repository.MoviesRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import static com.real.interview.shared.utils.DateUtils.getNow;

@RequiredArgsConstructor
@Slf4j
@Service
public class MovieManagementService {

    private final MoviesRepository moviesRepository;

    public Movie create(CreateMovieRequest request) {
        Movie movie = Movie.builder()
                .title(request.getTitle())
                .releaseYear(request.getYear())
                .genre(request.getGenre())
                .createdDate(getNow())
                .lastModified(null)
                .build();

        return moviesRepository.save(movie);
    }


    public Movie update(String id, UpdateMovieRequest request) throws IllegalAccessException {
        Movie movie = moviesRepository.findById(id)
                .orElseThrow(() -> new IllegalAccessException(String.format("Movie by Id %s was not found", id)));

        movie.setTitle(request.getTitle());
        movie.setReleaseYear(request.getYear());
        movie.setGenre(request.getGenre());
        movie.setLastModified(getNow());

        return moviesRepository.save(movie);
    }

    public void delete(String id) throws IllegalAccessException {
        Movie movie = moviesRepository.findById(id)
                .orElseThrow(() -> new IllegalAccessException(String.format("Movie by Id %s was not found", id)));

        moviesRepository.delete(movie);
    }

    public Movie findById(String id) throws IllegalAccessException {
        Movie movie = moviesRepository.findById(id)
                .orElseThrow(() -> new IllegalAccessException(String.format("Movie by Id %s was not found", id)));

        return movie;
    }
}
