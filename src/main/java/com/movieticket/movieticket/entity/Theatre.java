package com.movieticket.movieticket.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "theatre")
@Data
public class Theatre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String location;
    private int totalSeats;
    private int availableSeats;
}