package com.real.interview.movies.controller;

import com.real.interview.movies.entity.Movie;
import com.real.interview.movies.model.CreateMovieRequest;
import com.real.interview.movies.model.UpdateMovieRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MovieCatalogControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    @Test
    void fullCrudFlow() {
        // 1. CREATE
        CreateMovieRequest createReq = new CreateMovieRequest("Inception", 2010, null);
        ResponseEntity<Movie> createResp =
                restTemplate.postForEntity(url("/movies"), createReq, Movie.class);

        assertEquals(HttpStatus.OK, createResp.getStatusCode());
        Movie created = createResp.getBody();
        assertNotNull(created);
        assertNotNull(created.getId());

        String movieId = created.getId();
        // 2. READ
        ResponseEntity<Movie> getResp =
                restTemplate.getForEntity(url("/movies/" + movieId), Movie.class);

        assertEquals(HttpStatus.OK, getResp.getStatusCode());
        assertEquals("Inception", Objects.requireNonNull(getResp.getBody()).getTitle());

        // 3. SEARCH by year
        Class<List> clazz = (Class) List.class;
        ResponseEntity<List> searchResp =
                restTemplate.getForEntity(url("/movies/catalog?year=2010"),clazz);

        assertEquals(HttpStatus.OK, searchResp.getStatusCode());
        assertEquals("Inception",((LinkedHashMap) searchResp.getBody().get(0)).get("title"));

        // 4. UPDATE
        UpdateMovieRequest updateReq = new UpdateMovieRequest("Inception Reloaded", 2010, null);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<UpdateMovieRequest> updateEntity = new HttpEntity<>(updateReq, headers);

        ResponseEntity<Movie> updateResp =
                restTemplate.exchange(url("/movies/" + movieId),
                        HttpMethod.PUT, updateEntity, Movie.class);

        assertEquals(HttpStatus.OK, updateResp.getStatusCode());
        assertEquals("Inception Reloaded", updateResp.getBody().getTitle());

        // 5. DELETE
        restTemplate.delete(url("/movies/" + movieId));
    }
}