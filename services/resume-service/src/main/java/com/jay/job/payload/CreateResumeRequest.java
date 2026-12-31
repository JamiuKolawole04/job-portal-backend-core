package com.jay.job.payload;

import com.jay.job.domain.ResumeTemplate;
import com.jay.job.domain.ResumeVisibility;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateResumeRequest {

    @NotBlank(message = "Resume title is required.")
    private String title;

    private ResumeTemplate template;

    private ResumeVisibility visibility;

    private Boolean isDefault;




}
