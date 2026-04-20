package com.movieticket.movieticket.repository;

import com.movieticket.movieticket.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
}