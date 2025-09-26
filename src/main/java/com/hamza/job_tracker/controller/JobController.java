package com.hamza.job_tracker.controller;

import com.hamza.job_tracker.entity.Entreprise;
import com.hamza.job_tracker.entity.Job;
import com.hamza.job_tracker.enums.JobStatus;
import com.hamza.job_tracker.repository.EntrepriseRepository;
import com.hamza.job_tracker.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;

@Controller
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private EntrepriseRepository entrepriseRepository;

    // Page d'accueil : Affiche la liste des offres
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listJobs", jobRepository.findAll());
        return "index";
    }

    // Affiche le formulaire pour ajouter une nouvelle offre
    @GetMapping("/showNewJobForm")
    public String showNewJobForm(Model model) {
        Job job = new Job();
        job.setDateCandidature(LocalDate.now());

        model.addAttribute("job", job);
        model.addAttribute("allEntreprises", entrepriseRepository.findAll());
        model.addAttribute("allStatuses", JobStatus.values());
        return "new_job_form";
    }

    // Affiche la page de détails d'une offre
    @GetMapping("/job/{id}")
    public String viewJobDetails(@PathVariable("id") long id, Model model) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid job Id:" + id));
        model.addAttribute("job", job);
        return "job_details";
    }

    // Sauvegarde une offre (création ou mise à jour)
    @PostMapping("/saveJob")
    public String saveJob(@ModelAttribute("job") Job job) {
        Entreprise entrepriseFromForm = job.getEntreprise();

        // Si l'entreprise a un ID, on la met à jour. Sinon on la crée.
        // Cette logique gère aussi bien le formulaire de création que de modification.
        entrepriseRepository.save(entrepriseFromForm);

        // On s'assure que le job est bien lié à l'entreprise sauvegardée
        job.setEntreprise(entrepriseFromForm);

        // On sauvegarde le job
        jobRepository.save(job);

        return "redirect:/";
    }

    // =====================================================================
    // ROUTE POUR AFFICHER LE FORMULAIRE DE MODIFICATION (UPDATE)
    // =====================================================================
    @GetMapping("/showUpdateForm/{id}")
    public String showUpdateForm(@PathVariable(value = "id") long id, Model model) {
        // 1. Récupérer le Job à modifier depuis la base de données
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid job Id:" + id));

        // 2. Placer cet objet Job dans le modèle pour pré-remplir le formulaire
        model.addAttribute("job", job);
        model.addAttribute("allStatuses", JobStatus.values());

        // 3. Renvoyer vers la page du formulaire de modification
        return "update_job_form";
    }

    // =====================================================================
    // ROUTE POUR LA SUPPRESSION (DELETE)
    // =====================================================================
    @GetMapping("/deleteJob/{id}")
    public String deleteJob(@PathVariable(value = "id") long id) {
        // 1. Appeler la méthode pour supprimer le job par son ID
        this.jobRepository.deleteById(id);

        // 2. Rediriger vers la page d'accueil pour voir la liste mise à jour
        return "redirect:/";
    }
}