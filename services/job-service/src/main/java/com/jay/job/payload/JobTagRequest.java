package com.jay.job.payload;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JobTagRequest {

    @NotBlank(message = "Tag name is required")
    private String name;
}
