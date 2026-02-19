package com.example.careertracker;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    // No code needed here! Spring handles the SQL automatically.
    List<Job> findByCompanyNameContainingIgnoreCase(String companyName);

}