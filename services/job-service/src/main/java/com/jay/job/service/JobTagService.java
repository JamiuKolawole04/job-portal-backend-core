package com.jay.job.service;

import com.jay.job.dto.response.JobTagResponse;
import com.jay.job.model.JobTag;
import com.jay.job.payload.JobTagRequest;

import java.util.List;
import java.util.Set;

public interface JobTagService {
    JobTagResponse createTag(JobTagRequest request);
    JobTagResponse getById(Long id);
    List<JobTagResponse> getAllTags();
    JobTagResponse updateTag(Long id, JobTagRequest request);
    void deleteTag(Long id);
    JobTag getTagByEntityId(Long id);
    Set<JobTag> getTagsByIds(Set<Long> ids);
}
