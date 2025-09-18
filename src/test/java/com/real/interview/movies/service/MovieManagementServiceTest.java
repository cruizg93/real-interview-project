package com.real.interview.movies.service;

import com.real.interview.movies.entity.Movie;
import com.real.interview.movies.model.CreateMovieRequest;
import com.real.interview.movies.repository.MoviesRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class MovieManagementServiceTest {
    private final MoviesRepository moviesRepository = Mockito.mock(MoviesRepository.class);
    private final MovieManagementService service = new MovieManagementService(moviesRepository);

    @Test
    void assertCreateMovieEntityMappingTest(){
        String title = "First movie";
        final CreateMovieRequest request = new CreateMovieRequest(title, 2025, null);

        Movie movie = new Movie();
        ArgumentCaptor<Movie> mappedMovie = ArgumentCaptor.forClass(Movie.class);
        when(moviesRepository.save(mappedMovie.capture())).thenReturn(movie);

        service.create(request);

        Movie captured = mappedMovie.getValue();
        assertEquals(title, captured.getTitle());
        assertEquals(2025, captured.getReleaseYear());
        assertNull( captured.getGenre());
    }

    @Test
    void updateThrowsExceptionTest() {
        when(moviesRepository.findById(anyString())).thenReturn(Optional.empty());
        assertThrows(IllegalAccessException.class, () -> service.update("ID", null));
    }


    @Test
    void deleteThrowsExceptionTest() {
        when(moviesRepository.findById(anyString())).thenReturn(Optional.empty());
        assertThrows(IllegalAccessException.class, () -> service.delete("ID"));
    }

}