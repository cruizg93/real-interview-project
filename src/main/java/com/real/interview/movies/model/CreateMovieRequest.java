package com.real.interview.movies.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CreateMovieRequest implements Serializable {

    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "Year is required")
    private Integer year;

    private String genre;
}
