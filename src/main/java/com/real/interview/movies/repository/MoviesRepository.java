package com.real.interview.movies.repository;

import com.real.interview.movies.entity.Movie;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MoviesRepository extends CrudRepository<Movie, String> {

    List<Movie> findAllByTitleIgnoreCase(String title);
    List<Movie> findAllByTitleIgnoreCaseAndYear(String title, Integer year);
    List<Movie> findAllByYear(Integer year);
}
