package com.jay.job.dto.response;

import com.jay.job.domain.ProficiencyLevel;
import lombok.Data;

@Data
public class ResumeSkillResponse {
    private Long id;
    private String skillName;
    private ProficiencyLevel proficiencyLevel;
    private Integer yearOfExperience;
    private Integer displayOrder = 0;
}
