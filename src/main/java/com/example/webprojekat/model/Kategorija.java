package com.example.webprojekat.model;

import jakarta.persistence.*;

@Entity
public class Kategorija {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String naziv;
    @Column
    private String opis;
}
