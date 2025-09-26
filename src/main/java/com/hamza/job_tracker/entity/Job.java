package com.hamza.job_tracker.entity;

import com.hamza.job_tracker.enums.JobStatus;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;


    @Column(nullable = true)
    private LocalDate dateLancement;

    // CHAMP EXISTANT : Date où VOUS avez postulé.
    private LocalDate dateCandidature;

    private String siteRecommandation;
    private String urlOffre;

    @Enumerated(EnumType.STRING)
    private JobStatus status;

    @ManyToOne
    @JoinColumn(name = "entreprise_id", nullable = false)
    private Entreprise entreprise;
}