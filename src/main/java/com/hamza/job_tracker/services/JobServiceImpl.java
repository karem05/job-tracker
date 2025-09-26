package com.hamza.job_tracker.services;


import com.hamza.job_tracker.entity.Entreprise;
import com.hamza.job_tracker.entity.Job;
import com.hamza.job_tracker.repository.EntrepriseRepository;
import com.hamza.job_tracker.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service // Annotation cruciale pour que Spring reconnaisse ce composant comme un service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private EntrepriseRepository entrepriseRepository;

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    @Override
    @Transactional // Assure que toutes les opérations sur la BDD se font en une seule transaction
    public Job saveJob(Job job) {
        // Logique métier qui était dans le controller :
        // Si l'entreprise est nouvelle (pas d'ID) ou a été modifiée, on la sauvegarde.
        Entreprise entreprise = job.getEntreprise();
        if (entreprise != null) {
            entrepriseRepository.save(entreprise);
        }
        return jobRepository.save(job);
    }

    @Override
    @Transactional
    public Job updateJob(Long id, Job jobDetails) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));

        // Mettre à jour les champs de l'offre existante
        existingJob.setNom(jobDetails.getNom());
        existingJob.setDescription(jobDetails.getDescription());
        existingJob.setDateLancement(jobDetails.getDateLancement());
        existingJob.setDateCandidature(jobDetails.getDateCandidature());
        existingJob.setSiteRecommandation(jobDetails.getSiteRecommandation());
        existingJob.setUrlOffre(jobDetails.getUrlOffre());
        existingJob.setStatus(jobDetails.getStatus());

        // Gérer la mise à jour de l'entreprise
        Entreprise entrepriseDetails = jobDetails.getEntreprise();
        if (entrepriseDetails != null) {
            // Si une entreprise existante est fournie, on la récupère
            Entreprise entreprise = entrepriseRepository.findById(entrepriseDetails.getId())
                    .orElseThrow(() -> new RuntimeException("Entreprise not found"));
            existingJob.setEntreprise(entreprise);
        }

        return jobRepository.save(existingJob);
    }


    @Override
    public void deleteJob(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new RuntimeException("Job not found with id: " + id);
        }
        jobRepository.deleteById(id);
    }
}