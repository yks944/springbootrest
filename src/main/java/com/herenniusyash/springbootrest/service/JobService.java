package com.herenniusyash.springbootrest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.herenniusyash.springbootrest.model.JobPost;
import com.herenniusyash.springbootrest.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    @Autowired
    public JobRepo repo;
    public List<JobPost> getAllJobs() {
        return repo.findAll();
    }

    public void addJobPost(JobPost jobPost) {
        repo.save(jobPost);

    }

    public JobPost getJobPostById(int jobPostId) {
        return repo.findById(jobPostId).orElse(new JobPost());
    }

    public void updateJobPost(JobPost jobPost)
    {
        repo.save(jobPost);
    }

    public void deleteJobPost(int jobPostId)
    {
        repo.deleteById(jobPostId);
    }

    public void loadData() {
        ArrayList<JobPost> jobs = new ArrayList<>();
        jobs.add(new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")));

        jobs.add(
                new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React",
                        3, List.of("HTML", "CSS", "JavaScript", "React")));

        jobs.add(new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                List.of("Python", "Machine Learning", "Data Analysis")));

        jobs.add(new JobPost(4, "Network Engineer",
                "Design and implement computer networks for efficient data communication", 5,
                List.of("Networking", "Cisco", "Routing", "Switching")));

        jobs.add(new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android",
                        3, List.of("iOS Development", "Android Development", "Mobile App")));


        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
}
