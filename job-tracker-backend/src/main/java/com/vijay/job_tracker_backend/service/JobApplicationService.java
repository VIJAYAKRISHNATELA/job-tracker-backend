package com.vijay.job_tracker_backend.service;
import com.vijay.job_tracker_backend.entity.JobApplication;
import com.vijay.job_tracker_backend.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository){
        this.repository=repository;
    }

    public JobApplication saveJobApplication(JobApplication jobApplication){
        return repository.save(jobApplication);
    }

    public List<JobApplication> getAllApplications(){
       return repository.findAll();
    }

    public JobApplication getApplicationById(Long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Job application not found with id: "+id));
    }

    public void deleteApplicationById(Long id){
         repository.deleteById(id);
    }

}
