package com.movieticket.movieticket.controller;

import com.movieticket.movieticket.entity.Movie;
import com.movieticket.movieticket.entity.Show;
import com.movieticket.movieticket.entity.Theatre;
import com.movieticket.movieticket.repository.MovieRepository;
import com.movieticket.movieticket.repository.ShowRepository;
import com.movieticket.movieticket.repository.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/show")
public class ShowController {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private TheatreRepository theatreRepository;

    @Autowired
    private MovieRepository movieRepository;

    @PostMapping
    public Show create(@RequestBody Show show) {

        // 🔥 FETCH FROM DB (VERY IMPORTANT)
        Theatre theatre = theatreRepository.findById(show.getTheatre().getId())
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        Movie movie = movieRepository.findById(show.getMovie().getId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        // 🔥 SET MANAGED OBJECTS
        show.setTheatre(theatre);
        show.setMovie(movie);

        return showRepository.save(show);
    }

    @GetMapping
    public List<Show> getAll() {
        return showRepository.findAll();
    }
}