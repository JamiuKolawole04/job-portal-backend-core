package com.jay.job.service;

import com.jay.job.dto.response.JobTagResponse;
import com.jay.job.model.JobTag;
import com.jay.job.payload.JobTagRequest;

import java.util.List;

public interface JobTagService {
    JobTagResponse createTag(JobTagRequest request);
    JobTagResponse getById(Long id);
    List<JobTagResponse> getAllTags();
    JobTagResponse updateTag(Long id, JobTagRequest request);
    void deleteTag(Long id);
    JobTag getTagByEntityId(Long id);
}
