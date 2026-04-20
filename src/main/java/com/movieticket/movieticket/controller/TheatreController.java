package com.movieticket.movieticket.controller;

import com.movieticket.movieticket.entity.Theatre;
import com.movieticket.movieticket.service.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/theatre")
public class TheatreController {

    @Autowired
    private TheatreService theatreService;

    @PostMapping
    public Theatre addTheatre(@RequestBody Theatre theatre) {
        return theatreService.save(theatre);
    }
    @GetMapping
    public List<Theatre> getAllTheatres() {
        return theatreService.getAll();
    }

    @GetMapping("/{id}")
    public Theatre getById(@PathVariable int id) {
        return theatreService.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        theatreService.delete(id);
        return "Deleted successfully";
    }
}