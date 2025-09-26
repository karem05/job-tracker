package com.hamza.job_tracker.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Data
@Entity
public class Entreprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom; // Le nom reste probablement obligatoire
    private String secteur;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String adresse;

    // On rend ces deux champs explicitement optionnels
    @Column(nullable = true)
    private String telephone;

    @Column(nullable = true)
    private String email;

    @OneToMany(mappedBy = "entreprise")
    private Set<Job> jobs;
}