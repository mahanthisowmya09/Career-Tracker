package com.example.careertracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller // Ensures we return HTML templates instead of raw text
public class JobController {

    @Autowired
    private JobService jobService;

    // 1. Display the list of jobs with optional Search functionality
    @GetMapping("/")
    public String viewHomePage(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        List<Job> listJobs;

        if (keyword != null && !keyword.isEmpty()) {
            listJobs = jobService.searchJobs(keyword);
            model.addAttribute("keyword", keyword); // Keeps the search term in the input box
        } else {
            listJobs = jobService.getAllJobs(); // Fetches all jobs if no search is performed
        }

        model.addAttribute("listJobs", listJobs);
        return "index"; // Looks for index.html in templates
    }

    // 2. Show the form to add a new job application
    @GetMapping("/showNewJobForm")
    public String showNewJobForm(Model model) {
        Job job = new Job();
        model.addAttribute("job", job);
        return "new_job"; // Points to new_job.html
    }

    // 3. Save the job application (used for both Create and Update)
    @PostMapping("/saveJob")
    public String saveJob(@ModelAttribute("job") Job job) {
        jobService.saveJob(job);
        return "redirect:/"; // Redirects back to the home page after saving
    }

    // 4. Show the form for updating an existing application
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        Job job = jobService.getJobById(id);
        model.addAttribute("job", job);
        return "update_job"; // Points to update_job.html
    }

    // 5. Delete an application
    @GetMapping("/deleteJob/{id}")
    public String deleteJob(@PathVariable(value = "id") long id) {
        this.jobService.deleteJobById(id);
        return "redirect:/";
    }
}