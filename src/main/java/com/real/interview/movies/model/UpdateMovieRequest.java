package com.real.interview.movies.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
public class UpdateMovieRequest implements Serializable {

    private String title;

    private Integer year;

    private String genre;
}
