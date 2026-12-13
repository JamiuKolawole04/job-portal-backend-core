package com.jay.job.service;

import com.jay.job.dto.response.JobCategoryResponse;
import com.jay.job.model.JobCategory;
import com.jay.job.payload.JobCategoryRequest;

import java.util.List;

public interface JobCategoryService {
    JobCategoryResponse createJobCategory(JobCategoryRequest request);

    List<JobCategoryResponse> getAllJobCategories();

    JobCategoryResponse getJobCategoryById(Long jobCategoryId);

    JobCategoryResponse updateJobCategory(Long jobCategoryId, JobCategoryRequest request);

    void deleteJobCategory(Long jobCategoryId);

    JobCategory getJobCategoryByEntityId(Long jobCategoryId);
}
