package com.example.webprojekat.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

enum Uloga {KORISNIK, ADMINISTRATOR}

@Entity
public class Korisnik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String ime;
    @Column
    private String prezime;

    @Column(unique = true, nullable = false)
    private String email;

    @Column
    private String sifra;
    @Column
    private LocalDate datumRodjenja;

    @Column
    @Enumerated(EnumType.STRING)
    private Uloga uloga;

    @Column
    private String profilnaSlika;

    @Column
    private LocalDateTime datumRegistracije;

    @Column
    private boolean blokiran;
}
