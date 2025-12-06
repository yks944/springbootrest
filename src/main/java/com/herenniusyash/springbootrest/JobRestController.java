package com.herenniusyash.springbootrest;

import com.herenniusyash.springbootrest.model.JobPost;
import com.herenniusyash.springbootrest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JobRestController {

    @Autowired
    private JobService service;


    @GetMapping(path="jobPosts",produces = "application/json")
    public List<JobPost> getAllJobs() {
        return service.getAllJobs();

    }

    @GetMapping("jobPost/{jobPostId}")
    public JobPost getJobPost(@PathVariable("jobPostId") int jobPostId) {
        return service.getJobPostById(jobPostId);
    }

    @GetMapping("jobPost/keyword/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword)
    {
        return service.search(keyword);
    }

    @PostMapping("jobPost")
    public JobPost addJob(@RequestBody JobPost jobPost)
    {
        service.addJobPost(jobPost);
        return  service.getJobPostById(jobPost.getPostId());
    }

    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost)
    {
        service.updateJobPost(jobPost);
        return  service.getJobPostById(jobPost.getPostId());
    }

    @GetMapping("load")
    public String loadData()
    {
        service.loadData();
        return "Success";
    }
}
