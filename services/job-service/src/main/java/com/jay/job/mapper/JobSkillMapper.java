package com.jay.job.mapper;

import com.jay.job.dto.response.JobSkillResponse;
import com.jay.job.model.JobSkill;

public class JobSkillMapper {
    public static JobSkillResponse toJobSkillResponse(JobSkill jobSkill) {
        JobSkillResponse jobSkillResponse = new JobSkillResponse();
        jobSkillResponse.setId(jobSkill.getId());
        jobSkillResponse.setName(jobSkill.getName());
        jobSkillResponse.setSlug(jobSkill.getSlug());
        jobSkillResponse.setActive(jobSkill.getActive());

        return jobSkillResponse;
    }
}
