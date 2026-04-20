package com.movieticket.movieticket.controller;

import com.movieticket.movieticket.entity.Movie;
import com.movieticket.movieticket.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.save(movie);
    }

    @GetMapping
    public List<Movie> getAllMovies() {
        return movieService.getAll();
    }
}