package com.example.JobApp;

import com.example.JobApp.model.JobPost;
import com.example.JobApp.sevice.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class JobController {
    @Autowired
    private JobService service;

    @GetMapping({"/", "home"})
    public String home(){
        return "home"; // This will return the home view
    }

    @GetMapping("addJob")
    public String addJob(){
        return "addjob"; // This will return the addJob view
    }

    @PostMapping("handleForm")
    public String handleForm(JobPost jobPost) {
        service.addJob(jobPost); // Call the service to add the job post
        return "success"; // This will return the success view
    }

    @GetMapping("viewallJobs")
    public String viewJobs(Model m){
        List<JobPost> jobs = service.getAllJobs(); // Call the service to get all job posts
        m.addAttribute("jobPosts", jobs); // Add the list of job posts to the model
        return "viewalljobs"; // This will return the viewAllJobs view
    }
}
