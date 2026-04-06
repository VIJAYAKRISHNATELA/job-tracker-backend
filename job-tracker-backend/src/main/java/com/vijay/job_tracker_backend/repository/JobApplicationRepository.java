package com.vijay.job_tracker_backend.repository;

import com.vijay.job_tracker_backend.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication,Long> {

    JobApplication delete();
}
