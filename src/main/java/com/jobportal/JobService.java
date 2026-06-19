package com.jobportal;

import java.util.List;

public interface JobService {

    Job saveJob(Job job);

    List<Job> getAllJobs();

    void deleteJob(Long id);
}