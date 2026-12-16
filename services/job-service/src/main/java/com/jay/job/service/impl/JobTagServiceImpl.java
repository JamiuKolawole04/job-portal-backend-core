package com.jay.job.service.impl;

import com.jay.job.dto.response.JobTagResponse;
import com.jay.job.model.JobTag;
import com.jay.job.payload.JobTagRequest;
import com.jay.job.service.JobTagService;

import java.util.List;

public class JobTagServiceImpl implements JobTagService {
    @Override
    public JobTagResponse createTag(JobTagRequest request) {
        return null;
    }

    @Override
    public JobTagResponse getById(Long id) {
        return null;
    }

    @Override
    public List<JobTagResponse> getAllTags() {
        return List.of();
    }

    @Override
    public JobTagResponse updateTag(Long id, JobTagRequest request) {
        return null;
    }

    @Override
    public void deleteTag(Long id) {

    }

    @Override
    public JobTag getTagByEntityId(Long id) {
        return null;
    }
}
