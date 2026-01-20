package com.devmarket.engine.entity;

import jakarta.persistence.*; // Indha import sariya irukanum
import lombok.Data;

@Entity  // Idhu dhaan mukkiyam!
@Table(name = "reviews")
@Data
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String comment;
    private int rating;

    @ManyToOne
    private User reviewer;

    @ManyToOne
    private Gig gig;
}