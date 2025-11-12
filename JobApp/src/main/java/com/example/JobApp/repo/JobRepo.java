package com.example.JobApp.repo;

import com.example.JobApp.model.JobPost;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class JobRepo {
    List<JobPost> jobs = new ArrayList<>(Arrays.asList(
            new JobPost(1, "Software Engineer", "Develop and maintain software applications", 2, List.of("Java", "Spring Boot")),
            new JobPost(2, "Data Scientist", "Analyze data and build predictive models", 3, List.of("Python", "Machine Learning")),
            new JobPost(3, "Web Developer", "Create and manage web applications", 1, List.of("HTML", "CSS", "JavaScript"))
    ));

    public List<JobPost> getAllJobs(){
        return jobs;
    }

    public void addJob(JobPost job){
        jobs.add(job);
        System.out.println(jobs);
    }

}
