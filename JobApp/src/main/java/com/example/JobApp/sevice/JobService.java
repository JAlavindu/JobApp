package com.example.JobApp.sevice;

import com.example.JobApp.model.JobPost;
import com.example.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo repo;

    public void addJob(JobPost jobpost){
        repo.addJob(jobpost);
    }

    public List<JobPost> getAllJobs() {
        // This method should return a list of all job posts
        return repo.getAllJobs(); // Placeholder for actual implementation
    }

    public void search(String keyword) {

    }
}
