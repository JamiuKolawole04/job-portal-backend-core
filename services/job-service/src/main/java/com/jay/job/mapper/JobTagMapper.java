package com.jay.job.mapper;

import com.jay.job.dto.response.JobTagResponse;
import com.jay.job.model.JobTag;

public class JobTagMapper {
    public static JobTagResponse toJobTagResponse(JobTag jobTag) {
        JobTagResponse jobTagResponse = new JobTagResponse();
        jobTagResponse.setId(jobTag.getId());
        jobTagResponse.setName(jobTag.getName());
        jobTagResponse.setSlug(jobTag.getSlug());

        return  jobTagResponse;
    }
}
