package com.jay.job.mapper;

import com.jay.job.dto.response.CompanyResponse;
import com.jay.job.dto.response.JobResponse;
import com.jay.job.dto.response.JobSkillResponse;
import com.jay.job.dto.response.JobTagResponse;
import com.jay.job.model.Job;
import com.jay.job.model.embeddable.JobLocation;
import com.jay.job.model.embeddable.SalaryRange;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

public class JobMapper {

    private JobMapper() {
    }

    public static JobResponse toResponse(Job job, CompanyResponse company) {
        if (job == null) {
            return null;
        }

        Set<JobSkillResponse> skills = job.getSkills() == null ?
                Collections.emptySet()
                : job.getSkills().stream().map(JobSkillMapper::toJobSkillResponse).collect(Collectors.toSet());

        Set<JobTagResponse> tags = job.getTags() == null ? Collections.emptySet() : job.getTags()
                .stream().map(JobTagMapper::toJobTagResponse).collect(Collectors.toSet());

        JobResponse response = new JobResponse();

        response.setId(job.getId());
        response.setTitle(job.getTitle());
        response.setDescription(job.getDescription());
        response.setRequirements(job.getRequirements());
        response.setResponsibilities(job.getResponsibilities());
        response.setBenefits(job.getBenefits());

        // Company
        response.setCompany(company);
        response.setEmployerId(job.getEmployerId());

        response.setCategory(JobCategoryMapper.toJobCategoryResponse(job.getCategory(), false));
        response.setSkills(skills);
        response.setTags(tags);

        // Location
        JobLocation location = job.getLocation();
        if (location != null) {
            response.setAddress(location.getAddress());
            response.setCity(location.getCity());
            response.setState(location.getState());
            response.setCountry(location.getCountry());
            response.setZipCode(location.getZipCode());
        }

        // Salary
        SalaryRange salary = job.getSalaryRange();
        if (salary != null) {
            response.setMinimumSalary(salary.getMinimumSalary());
            response.setMaximumSalary(salary.getMaximumSalary());
        }

        response.setJobType(job.getType());
        response.setWorkMode(job.getWorkMode());
        response.setExperienceLevel(job.getExperienceLevel());
        response.setStatus(job.getStatus());

        response.setOpenings(job.getOpenings());
        response.setApplicationDeadline(job.getApplicationDeadline());
        response.setExpiresAt(job.getExpiresAt());
        response.setActive(job.getActive());

        response.setCreatedAt(job.getCreatedAt());
        response.setUpdatedAt(job.getUpdatedAt());
        response.setPublishedAt(job.getPublishedAt());
        response.setClosedAt(job.getClosedAt());

        return response;
    }
}
