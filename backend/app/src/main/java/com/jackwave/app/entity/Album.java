package com.jackwave.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "albums")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Album {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "jamendo_id", nullable = false, unique = true)
    private Long jamendoId;

    @Column(nullable = false)
    private String title;

    private String cover;

    private LocalDate releaseDate;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private  Artist artist;
}
