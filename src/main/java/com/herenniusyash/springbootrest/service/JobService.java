package com.herenniusyash.springbootrest.service;

import java.util.List;

import com.herenniusyash.springbootrest.model.JobPost;
import com.herenniusyash.springbootrest.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    @Autowired
    public JobRepo repo;
    public List<JobPost> getAllJobs() {
        return repo.getAllJobs();


    }

    public void addJobPost(JobPost jobPost) {
        repo.addJobPost(jobPost);

    }


    public JobPost getJobPostById(int jobPostId) {
        return repo.getJobPostById(jobPostId);
    }

    public void updateJobPost(JobPost jobPost)
    {
          repo.updateJobPost(jobPost);
    }
}
