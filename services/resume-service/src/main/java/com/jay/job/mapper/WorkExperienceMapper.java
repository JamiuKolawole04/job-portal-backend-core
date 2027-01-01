package com.jay.job.mapper;

import com.jay.job.dto.response.WorkExperienceResponse;
import com.jay.job.model.WorkExperience;

public class WorkExperienceMapper {

    public static WorkExperienceResponse toWorkExperienceResponse(WorkExperience workExperience) {
        if (workExperience == null) {
            return null;
        }

        WorkExperienceResponse workExperienceResponse = new WorkExperienceResponse();
        workExperienceResponse.setId(workExperience.getId());
        workExperienceResponse.setCompanyName(workExperience.getCompanyName());
        workExperienceResponse.setCompanyLogoUrl(workExperience.getCompanyLogoUrl());
        workExperienceResponse.setJobTitle(workExperience.getJobTitle());
        workExperienceResponse.setEmploymentType(workExperience.getEmploymentType());
        workExperienceResponse.setLocation(workExperience.getLocation());
        workExperienceResponse.setStartDate(workExperience.getStartDate());
        workExperienceResponse.setEndDate(workExperience.getEndDate());
        workExperienceResponse.setIsCurrentJob(workExperience.getIsCurrentJob());
        workExperienceResponse.setDescription(workExperience.getDescription());
        workExperienceResponse.setTechnologies(workExperience.getTechnologies());
        workExperienceResponse.setDisplayOrder(workExperience.getDisplayOrder());

        return workExperienceResponse;
    }
}
