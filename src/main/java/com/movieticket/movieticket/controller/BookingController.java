package com.movieticket.movieticket.controller;

import com.movieticket.movieticket.dto.BookingRequest;
import com.movieticket.movieticket.dto.BookingResponse;
import com.movieticket.movieticket.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public BookingResponse book(@RequestBody BookingRequest request) {
        return bookingService.bookTicket(request);
    }
}