package com.movieticket.movieticket.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "booking")
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String userName;

    private int seatsBooked;

    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;
}