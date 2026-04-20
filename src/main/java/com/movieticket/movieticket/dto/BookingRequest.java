package com.movieticket.movieticket.dto;

import lombok.Data;

@Data
public class BookingRequest {

    private String userName;
    private int seatsBooked;
    private int showId;   // 🔥 instead of theatreId
}