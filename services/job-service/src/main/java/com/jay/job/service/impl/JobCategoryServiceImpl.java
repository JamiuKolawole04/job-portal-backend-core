package com.jay.job.service.impl;

import com.jay.job.dto.response.JobCategoryResponse;
import com.jay.job.mapper.JobCategoryMapper;
import com.jay.job.model.JobCategory;
import com.jay.job.payload.JobCategoryRequest;
import com.jay.job.repository.JobCategoryRepository;
import com.jay.job.service.JobCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobCategoryServiceImpl implements JobCategoryService {
    private final JobCategoryRepository jobCategoryRepository;
    @Override
    public JobCategoryResponse createJobCategory(JobCategoryRequest request) {
        if (jobCategoryRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Category name already exists, choose different name.");
        }
        JobCategory parent = null;
        if (request.getParentId() != null) {
            parent = getJobCategoryEntityById(request.getParentId());
        }

        String slug = generateUniqueSlug(request.getName());

        JobCategory category = JobCategory
                .builder()
                .name(request.getName())
                .slug(slug)
                .description(request.getDescription())
                .iconUrl(request.getIconUrl())
                .parent(parent)
                .build();

        JobCategory savedJobCategory  = jobCategoryRepository.save(category);
        return JobCategoryMapper.toJobCategoryResponse(savedJobCategory, true);
    }

    @Override
    public List<JobCategoryResponse> getAllJobCategories() {
        return jobCategoryRepository.findByActiveTrue().stream()
                .map(c-> JobCategoryMapper.toJobCategoryResponse(c, false))
                .collect(Collectors.toList());
    }

    @Override
    public JobCategoryResponse getJobCategoryById(Long jobCategoryId) {
        JobCategory jobCategory = getJobCategoryEntityById(jobCategoryId);
        return JobCategoryMapper.toJobCategoryResponse(jobCategory, true);
    }

    @Override
    public JobCategoryResponse updateJobCategory(Long jobCategoryId, JobCategoryRequest request) {
        JobCategory jobCategory = getJobCategoryEntityById(jobCategoryId);

        if (!jobCategory.getName().equals(request.getName()) && jobCategoryRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Job category name already exists. Choose a different name");
        }

        JobCategory parent = null;
        if (request.getParentId() != null) {
            if (request.getParentId().equals(jobCategoryId)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A job category cannot be its own parent");
            }
            parent = getJobCategoryEntityById(request.getParentId());
        }

        jobCategory.setName(request.getName());
        jobCategory.setDescription(request.getDescription());
        jobCategory.setIconUrl(request.getIconUrl());
        jobCategory.setParent(parent);

        JobCategory updatedJobCategory = jobCategoryRepository.save(jobCategory);
        return JobCategoryMapper.toJobCategoryResponse(updatedJobCategory, true);
    }

    @Override
    public void deleteJobCategory(Long jobCategoryId) {
        JobCategory jobCategory = getJobCategoryEntityById(jobCategoryId);
        jobCategory.setActive(false);
        jobCategoryRepository.save(jobCategory);

    }

    @Override
    public JobCategory getJobCategoryEntityById(Long jobCategoryId) {
        JobCategory job = jobCategoryRepository.findById(jobCategoryId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job category does not exist."));
        return job;
    }

    private String generateUniqueSlug(String name) {
        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("[\\s-]", "-");

        if (!jobCategoryRepository.existsBySlug(base)) {
            return base;
        }

        int counter = 1;
        while (jobCategoryRepository.existsBySlug(base + "-" + counter)) {
            counter++;
        }
        return base + "-" + counter;
    }
}
