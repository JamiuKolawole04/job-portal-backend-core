package com.jay.job.service.impl;

import com.jay.job.dto.response.JobSkillResponse;
import com.jay.job.model.JobSkill;
import com.jay.job.payload.JobSkillRequest;
import com.jay.job.service.JobSkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
@Service
public class JobSkillServiceImpl implements JobSkillService {
    @Override
    public JobSkillResponse createSkill(JobSkillRequest request) {
        return null;
    }

    @Override
    public List<JobSkillResponse> getAllSkills() {
        return List.of();
    }

    @Override
    public JobSkillResponse getSkillById(Long id) {
        return null;
    }

    @Override
    public JobSkillResponse updateSkill(Long id, JobSkillRequest request) {
        return null;
    }

    @Override
    public JobSkillResponse deleteSkill(Long id) {
        return null;
    }

    @Override
    public Set<JobSkill> getSkillsById(Set<Long> ids) {
        return Set.of();
    }
}
