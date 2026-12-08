package com.jay.job.service;


import com.jay.job.dto.request.JobRequest;
import com.jay.job.dto.response.JobResponse;
import com.jay.job.payload.JobSearchRequest;

import java.util.List;

public interface JobService {
    JobResponse createJob(Long employerId, JobRequest request);

    JobResponse getJobById(Long id);

    List<JobResponse> getJobs(JobSearchRequest request);

    List<JobResponse> getJobsByCompany(Long companyId);

    JobResponse updateJob(Long jobId, Long employerId, JobRequest request);

    JobResponse publishJob(Long jobId, Long employerId);

    JobResponse closeJob(Long jobId, Long employerId);

    JobResponse deleteJob(Long jobId, Long employerId);

    List<JobResponse> getAllJobsAdmin();
}
