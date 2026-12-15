package com.jay.job.dto.response;

import com.jay.job.domain.SkillCategory;
import lombok.Data;

@Data
public class JobSkillResponse {
    private Long id;
    private String name;
    private String slug;
    private SkillCategory category;
    private Boolean active;
}
