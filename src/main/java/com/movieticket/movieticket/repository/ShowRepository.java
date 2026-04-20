package com.movieticket.movieticket.repository;

import com.movieticket.movieticket.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowRepository extends JpaRepository<Show, Integer> {
}