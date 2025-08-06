package com.jonnes.JobApp.service;

import com.jonnes.JobApp.model.JobPost;
import com.jonnes.JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    JobRepo repo;

    public void addjob(JobPost jobPost){
        repo.addjob(jobPost);
    }
    public List<JobPost> getAlljobs(){
      return repo.getAlljobs();
    }
}
