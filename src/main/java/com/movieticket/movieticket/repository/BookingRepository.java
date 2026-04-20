package com.movieticket.movieticket.repository;

import com.movieticket.movieticket.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
}