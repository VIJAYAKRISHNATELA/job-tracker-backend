package com.vijay.job_tracker_backend.controller;
import com.vijay.job_tracker_backend.entity.JobApplication;
import com.vijay.job_tracker_backend.service.JobApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {
    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service){
        this.service=service;
    }

    @PostMapping()
    public JobApplication createJobApplication(@RequestBody JobApplication jobApplication)
    {
        return service.saveJobApplication(jobApplication);
    }

    @GetMapping()
    public List<JobApplication> getAllJobApplications(){
        return service.getAllApplications();
    }

    @GetMapping("/{id}")
    public JobApplication getApplicationById(@PathVariable("id") Long id){
        return service.getApplicationById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteJobApplication(@PathVariable("id") Long id){
         service.deleteApplicationById(id);
    }

}
