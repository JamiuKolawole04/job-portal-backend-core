package com.jay.job.service.impl;

import com.jay.job.dto.response.JobCategoryResponse;
import com.jay.job.model.JobCategory;
import com.jay.job.payload.JobCategoryRequest;
import com.jay.job.service.JobCategoryService;

import java.util.List;

public class JobCategoryServiceImpl implements JobCategoryService {
    @Override
    public JobCategoryResponse createJobCategory(JobCategoryRequest request) {
        return null;
    }

    @Override
    public List<JobCategoryResponse> getAllJobCategories() {
        return List.of();
    }

    @Override
    public JobCategoryResponse getJobCategoryById(Long jobCategoryId) {
        return null;
    }

    @Override
    public JobCategoryResponse updateJobCategory(Long jobCategoryId, JobCategoryRequest request) {
        return null;
    }

    @Override
    public void deleteJobCategory(Long jobCategoryId) {

    }

    @Override
    public JobCategory getJobCategoryByEntityId(Long jobCategoryId) {
        return null;
    }
}
