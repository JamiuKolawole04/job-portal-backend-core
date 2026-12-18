package com.jay.job.service.impl;

import com.jay.job.domain.JobStatus;
import com.jay.job.dto.request.JobRequest;
import com.jay.job.dto.response.CompanyResponse;
import com.jay.job.dto.response.JobResponse;
import com.jay.job.mapper.JobMapper;
import com.jay.job.model.Job;
import com.jay.job.model.JobCategory;
import com.jay.job.model.JobSkill;
import com.jay.job.model.JobTag;
import com.jay.job.model.embeddable.JobLocation;
import com.jay.job.model.embeddable.SalaryRange;
import com.jay.job.payload.JobSearchRequest;
import com.jay.job.repository.JobRepository;
import com.jay.job.repository.JobSpecification;
import com.jay.job.service.JobCategoryService;
import com.jay.job.service.JobService;
import com.jay.job.service.JobSkillService;
import com.jay.job.service.JobTagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class JobServiceImpl implements JobService {
    private final JobRepository jobRepository;
    private final JobCategoryService jobCategoryService;
    private final JobSkillService jobSkillService;
    private final JobTagService jobTagService;

    @Override
    public JobResponse createJob(Long employerId, JobRequest request) {
        JobCategory jobCategory = jobCategoryService.getJobCategoryEntityById(request.getCategoryId());

        Set<JobSkill> skills = request.getSkillIds() != null ?
                jobSkillService.getSkillsByIds(request.getSkillIds())
                : Collections.emptySet();
        Set<JobTag> tags = request.getTagIds() != null ?
                jobTagService.getTagsByIds(request.getTagIds())
                : Collections.emptySet();

        Long companyId = 10L;

        Job job = Job
                .builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .requirements(request.getRequirements())
                .responsibilities(request.getResponsibilities())
                .benefits(request.getBenefits())
               .companyId(companyId)
                .employerId(employerId)
                .category(jobCategory)
                .skills(skills)
                .tags(tags)
                .location(buildLocation(request))
                .salaryRange(buildSalaryRange(request))
                .type(request.getJobType())
                .workMode(request.getWorkMode())
                .experienceLevel(request.getExperienceLevel())
                .openings(request.getOpenings() != null ? request.getOpenings() : 1)
                .applicationDeadline(request.getApplicationDeadline())
                .expiresAt(request.getExpiresAt())
                .build();

        Job savedJob = jobRepository.save(job);

        return convertToResponse(savedJob);
    }

    private SalaryRange buildSalaryRange(JobRequest request) {
        return SalaryRange
                .builder()
                .minimumSalary(request.getMinimumSalary())
                .maximumSalary(request.getMaximumSalary())
                .build();
    }

    private JobLocation buildLocation(JobRequest request) {
        return JobLocation
                .builder()
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .zipCode(request.getZipCode())
                .build();
    }

    private JobResponse convertToResponse(Job savedJob) {
        CompanyResponse companyResponse = new CompanyResponse();

        companyResponse.setId(savedJob.getCompanyId());

        return JobMapper.toResponse(savedJob, companyResponse);
    }

    @Override
    public JobResponse getJobById(Long id) {
        Job job = jobRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));

        return convertToResponse(job);
    }

    @Override
    public List<JobResponse> getJobs(JobSearchRequest request) {
        List<Job> jobs = jobRepository.findAll(JobSpecification.build(request));

        return jobs.stream().map(this::convertToResponse).collect(Collectors.toList());

    }

    @Override
    public List<JobResponse> getJobsByCompany(Long companyId) {
        List<Job> jobs = jobRepository.findByCompanyId(companyId);

        return jobs.stream().map(this::convertToResponse).collect(Collectors.toList());

    }

    @Override
    public JobResponse updateJob(Long jobId, Long employerId, JobRequest request) {
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));

        assertEmployer(job, employerId);

        JobCategory jobCategory = jobCategoryService.getJobCategoryEntityById(request.getCategoryId());

        Set<JobSkill> skills = request.getSkillIds() != null ?
                jobSkillService.getSkillsByIds(request.getSkillIds())
                : Collections.emptySet();
        Set<JobTag> tags = request.getTagIds() != null ?
                jobTagService.getTagsByIds(request.getTagIds())
                : Collections.emptySet();

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setRequirements(request.getRequirements());
        job.setResponsibilities(request.getResponsibilities());
        job.setBenefits(request.getBenefits());
         job.setCategory(jobCategory);
         job.setSkills(skills);
         job.setTags(tags);
        job.setLocation(buildLocation(request));
        job.setSalaryRange(buildSalaryRange(request));
        job.setType(request.getJobType());
        job.setWorkMode(request.getWorkMode());
        job.setExperienceLevel(request.getExperienceLevel());
        job.setOpenings(request.getOpenings() != null ? request.getOpenings() : job.getOpenings());
        job.setApplicationDeadline(request.getApplicationDeadline());
        job.setExpiresAt(request.getExpiresAt());

        return convertToResponse(jobRepository.save(job));
    }

    @Override
    public JobResponse publishJob(Long jobId, Long employerId) {

        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found."));

        assertEmployer(job, employerId);
        if (job.getStatus() == JobStatus.CLOSED || job.getStatus() == JobStatus.EXPIRED) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Job expired");
        }
        job.setStatus(JobStatus.OPEN);
        job.setPublishedAt(LocalDateTime.now());
        job.setActive(true);

        return convertToResponse(jobRepository.save(job));
    }

    private void assertEmployer(Job job, Long employerId) {
        if (!job.getEmployerId().equals(employerId)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not the employer who posted this job");
        }
    }

    @Override
    public JobResponse closeJob(Long jobId, Long employerId) {
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found."));
        assertEmployer(job, employerId);

        job.setStatus(JobStatus.CLOSED);
        job.setClosedAt(LocalDateTime.now());
        job.setActive(false);

        return convertToResponse(jobRepository.save(job));
    }

    @Override
    public void deleteJob(Long jobId, Long employerId) {
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found."));
        assertEmployer(job, employerId);

        jobRepository.delete(job);
    }

    @Override
    public List<JobResponse> getAllJobsAdmin() {
        return jobRepository.findAll().stream().map(this::convertToResponse).collect(Collectors.toList());
    }
}
