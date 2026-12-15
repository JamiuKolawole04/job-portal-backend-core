package com.jay.job.payload;

import com.jay.job.domain.SkillCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class JobSkillRequest {

    @NotBlank(message = "Skill name is required.")
    private String name;

    @NotNull(message = "Skill category is required.")
    private SkillCategory category;
}
