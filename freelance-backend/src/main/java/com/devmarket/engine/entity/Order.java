package com.devmarket.engine.entity;

import jakarta.persistence.*; // Idhu dhaan mukkiyamaana import
import lombok.Data;

@Entity // Indha annotation dhaan Spring Boot-ku idhu Table nu sollum
@Table(name = "orders") // 'order' is a reserved keyword in SQL, so 'orders' nu vaiyunga
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String stripePaymentId;
    private String status;

    @ManyToOne
    private User buyer;
}