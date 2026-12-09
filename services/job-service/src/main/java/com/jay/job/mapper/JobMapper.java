package com.jay.job.mapper;

import com.jay.job.dto.response.CompanyResponse;
import com.jay.job.dto.response.JobResponse;
import com.jay.job.model.Job;
import com.jay.job.model.embeddable.JobLocation;
import com.jay.job.model.embeddable.SalaryRange;

public class JobMapper {

    private JobMapper() {
    }

    public static JobResponse toResponse(Job job, CompanyResponse company) {
        if (job == null) {
            return null;
        }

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
