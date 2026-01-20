package com.devmarket.engine.entity;

import jakarta.persistence.*; // Indha import mukkiyam
import lombok.Data;
import java.util.List;

@Entity  // Indha line irukah-nu check pannunga
@Table(name = "gigs")
@Data
public class Gig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private double price;

    @ManyToOne
    private User seller;

    @OneToMany(mappedBy = "gig")
    private List<Review> reviews;
}