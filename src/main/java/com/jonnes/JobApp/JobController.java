package com.jonnes.JobApp;

import com.jonnes.JobApp.model.JobPost;
import com.jonnes.JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class JobController {
    @Autowired
    private JobService service;

    @GetMapping({"/", "home"})
    public String home() {
        return "home";
    }

    @GetMapping("/viewalljobs")
    public String viewAlljobs() {
        return "viewalljobs";
    }

    @GetMapping("/addjob")
    public String addjob() {
        return "addjob";
    }


    @PostMapping("/handleForm")
    public String handleForm(JobPost job) {
        service.addjob(job);
        return "success";
    }
}

