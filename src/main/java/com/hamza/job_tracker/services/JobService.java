package com.hamza.job_tracker.services;

import com.hamza.job_tracker.entity.Job;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
public interface JobService {
    List<Job> getAllJobs();
    Optional<Job> getJobById(Long id);
    Job saveJob(Job job);
    Job updateJob(Long id, Job jobDetails);
    void deleteJob(Long id);
}