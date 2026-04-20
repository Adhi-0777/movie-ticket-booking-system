package com.movieticket.movieticket.service;

import com.movieticket.movieticket.entity.Theatre;
import com.movieticket.movieticket.repository.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    @Autowired
    private TheatreRepository theatreRepository;

    public Theatre save(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    public List<Theatre> getAll() {
        return theatreRepository.findAll();
    }

    public Theatre getById(int id) {
        return theatreRepository.findById(id).orElse(null);
    }

    public void delete(int id) {
        theatreRepository.deleteById(id);
    }
}