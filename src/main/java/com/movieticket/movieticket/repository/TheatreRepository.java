package com.movieticket.movieticket.repository;

import com.movieticket.movieticket.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TheatreRepository extends JpaRepository<Theatre, Integer> {
}