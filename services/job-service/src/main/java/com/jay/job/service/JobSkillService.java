package com.jay.job.service;

import com.jay.job.dto.response.JobSkillResponse;
import com.jay.job.model.JobSkill;
import com.jay.job.payload.JobSkillRequest;

import java.util.List;
import java.util.Set;

public interface JobSkillService {
    JobSkillResponse createSkill(JobSkillRequest request);

    List<JobSkillResponse> getAllSkills();

    JobSkillResponse getSkillById(Long id);

    JobSkillResponse updateSkill(Long id, JobSkillRequest request);

    JobSkillResponse deleteSkill(Long id);

    Set<JobSkill> getSkillsById(Set<Long> ids);
}
