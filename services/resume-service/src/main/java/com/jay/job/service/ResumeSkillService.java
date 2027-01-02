package com.jay.job.service;

import com.jay.job.dto.response.ResumeSkillResponse;
import com.jay.job.payload.AddResumeSkillRequest;

import java.util.List;

public interface ResumeSkillService {
    ResumeSkillResponse addSkill(Long resumeId, Long candidateId, AddResumeSkillRequest request);

    List<ResumeSkillResponse> getSkills(Long resumeId);

    ResumeSkillResponse updateSkill(Long skillId, Long resumeId, Long candidateId, AddResumeSkillRequest request);

    void deleteSkill(Long skillId, Long resumeId, Long candidateId);
}
