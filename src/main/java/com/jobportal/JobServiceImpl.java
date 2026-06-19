package com.jobportal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository repo;

    @Override
    public Job saveJob(Job job) {
        return repo.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    @Override
    public void deleteJob(Long id) {
        repo.deleteById(id);
    }
}