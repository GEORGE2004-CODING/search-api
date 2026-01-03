package com.example.Search_API.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String descriptio;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Category category;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
