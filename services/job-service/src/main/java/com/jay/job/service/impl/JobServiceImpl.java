package com.jay.job.service.impl;

import com.jay.job.dto.request.JobRequest;
import com.jay.job.dto.response.JobResponse;
import com.jay.job.payload.JobSearchRequest;
import com.jay.job.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class JobServiceImpl implements JobService {
    @Override
    public JobResponse createJob(Long employerId, JobRequest request) {
        return null;
    }

    @Override
    public JobResponse getJobById(Long id) {
        return null;
    }

    @Override
    public List<JobResponse> getJobs(JobSearchRequest request) {
        return List.of();
    }

    @Override
    public List<JobResponse> getJobsByCompany(Long companyId) {
        return List.of();
    }

    @Override
    public JobResponse updateJob(Long jobId, Long employerId, JobRequest request) {
        return null;
    }

    @Override
    public JobResponse publishJob(Long jobId, Long employerId) {
        return null;
    }

    @Override
    public JobResponse closeJob(Long jobId, Long employerId) {
        return null;
    }

    @Override
    public JobResponse deleteJob(Long jobId, Long employerId) {
        return null;
    }

    @Override
    public List<JobResponse> getAllJobsAdmin() {
        return List.of();
    }
}
