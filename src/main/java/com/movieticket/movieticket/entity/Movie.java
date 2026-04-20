package com.movieticket.movieticket.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "movie")
@Data
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String genre;
    private int duration;

    @ManyToOne
    @JoinColumn(name = "theatre_id")
    private Theatre theatre;
}