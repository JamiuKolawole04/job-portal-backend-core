package com.jay.job.payload;

import com.jay.job.domain.ExperienceLevel;
import com.jay.job.domain.JobStatus;
import com.jay.job.domain.JobType;
import com.jay.job.domain.WorkMode;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class JobSearchRequest {
    private String keyword;

    private Long categoryId;

    private List<Long> skillIds;

    private List<Long> tagIds;

    private Long companyId;

    private String location;

    private BigDecimal minSalary;

    private BigDecimal maxSalary;

    private JobType jobType;

    private WorkMode workMode;

    private ExperienceLevel experienceLevel;

    private JobStatus status;

    private Integer minOpenings;
    private Integer maxOpenings;
}
