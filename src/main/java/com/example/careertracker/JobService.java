package com.example.careertracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    // Fetch all applications for the dashboard
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Save or update an application
    public void saveJob(Job job) {
        jobRepository.save(job);
    }

    // Remove an application
    public void deleteJobById(long id) {
        jobRepository.deleteById(id);
    }

    // Find a specific job to update it
    public Job getJobById(long id) {
        return jobRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Job not found for id :: " + id));
    }

    // New: Logic to search by company name
    public List<Job> searchJobs(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return jobRepository.findByCompanyNameContainingIgnoreCase(keyword);
        }
        return jobRepository.findAll();
    }
}