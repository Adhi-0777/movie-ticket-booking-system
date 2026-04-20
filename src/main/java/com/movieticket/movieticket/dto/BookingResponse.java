package com.movieticket.movieticket.dto;

import lombok.Data;

@Data
public class BookingResponse {

    private String message;
    private int bookingId;
    private int remainingSeats;
}