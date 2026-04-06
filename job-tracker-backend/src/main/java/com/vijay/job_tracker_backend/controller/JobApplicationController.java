package com.vijay.job_tracker_backend.controller;

import com.vijay.job_tracker_backend.service.JobApplicationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {
    private final JobApplicationService service;

    public JobApplicationController(JobApplicationController service){
        this.service=service;
    }

    @PostMapping("/create")
    public void createJobApplication()
    {

    }


}
