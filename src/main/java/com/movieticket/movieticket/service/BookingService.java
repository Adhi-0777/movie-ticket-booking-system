package com.movieticket.movieticket.service;

import com.movieticket.movieticket.dto.BookingRequest;
import com.movieticket.movieticket.dto.BookingResponse;
import com.movieticket.movieticket.entity.Booking;
import com.movieticket.movieticket.entity.Show;
import com.movieticket.movieticket.exception.ResourceNotFoundException;
import com.movieticket.movieticket.repository.BookingRepository;
import com.movieticket.movieticket.repository.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ShowRepository showRepository;

    public synchronized BookingResponse bookTicket(BookingRequest request) {

        if (request.getSeatsBooked() <= 0) {
            throw new RuntimeException("Invalid seat count");
        }

        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new ResourceNotFoundException("Show not found"));

        if (show.getAvailableSeats() < request.getSeatsBooked()) {
            throw new RuntimeException("Not enough seats available");
        }

        // 🔥 Update seats
        show.setAvailableSeats(
                show.getAvailableSeats() - request.getSeatsBooked()
        );

        // 🔥 Create booking
        Booking booking = new Booking();
        booking.setUserName(request.getUserName());
        booking.setSeatsBooked(request.getSeatsBooked());
        booking.setShow(show);

        showRepository.save(show);
        bookingRepository.save(booking);

        BookingResponse response = new BookingResponse();
        response.setMessage("Booking successful");
        response.setBookingId(booking.getId());
        response.setRemainingSeats(show.getAvailableSeats());

        return response;
    }
}