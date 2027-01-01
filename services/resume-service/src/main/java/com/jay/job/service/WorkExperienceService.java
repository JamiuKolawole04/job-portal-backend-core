package com.jay.job.service;

import com.jay.job.dto.response.WorkExperienceResponse;
import com.jay.job.model.WorkExperience;
import com.jay.job.payload.AddWorkExperienceRequest;

import java.util.List;

public interface WorkExperienceService {
    WorkExperienceResponse addWorkExperience(Long resumeId, Long candidateId, AddWorkExperienceRequest request);

    List<WorkExperienceResponse> getWorkExperiences(Long resumeId);

    WorkExperienceResponse updateWorkExperience(Long resumeId, Long candidateId, Long workExperienceId, AddWorkExperienceRequest request);

    void deleteWorkExperience(Long resumeId, Long workExperienceId, Long candidateId);

    WorkExperience getWorkExperienceEntity(Long workExperienceId);
}
