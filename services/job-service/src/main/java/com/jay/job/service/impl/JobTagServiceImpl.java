package com.jay.job.service.impl;

import com.jay.job.dto.response.JobTagResponse;
import com.jay.job.mapper.JobTagMapper;
import com.jay.job.model.JobTag;
import com.jay.job.payload.JobTagRequest;
import com.jay.job.repository.JobTagRepository;
import com.jay.job.service.JobTagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class JobTagServiceImpl implements JobTagService {
    private final JobTagRepository jobTagRepository;
    @Override
    public JobTagResponse createTag(JobTagRequest request) {
        if (jobTagRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Tag name already exists");
        }

        String slug = generateUniqueSlug(request.getName());

        JobTag jobTag = new JobTag();
        jobTag.setName(request.getName());
        jobTag.setSlug(slug);

        JobTag savedTag = jobTagRepository.save(jobTag);

        return JobTagMapper.toJobTagResponse(savedTag);
    }

    @Override
    public JobTagResponse getById(Long id) {
        JobTag jobTag = getTagByEntityId(id);
        return JobTagMapper.toJobTagResponse(jobTag);
    }

    @Override
    public List<JobTagResponse> getAllTags() {
        return jobTagRepository.findAll().stream().map(JobTagMapper::toJobTagResponse).collect(Collectors.toList());
    }

    @Override
    public JobTagResponse updateTag(Long id, JobTagRequest request) {
        JobTag jobTag = getTagByEntityId(id);

        if (!jobTag.getName().equals(request.getName())) {
            if (jobTagRepository.existsByName(request.getName())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Tag name already exists");
            }
            jobTag.setName(request.getName());
            jobTag.setSlug(generateUniqueSlug(request.getName()));
        }

        JobTag updatedTag = jobTagRepository.save(jobTag);

        return JobTagMapper.toJobTagResponse(updatedTag);

    }

    @Override
    public void deleteTag(Long id) {
        JobTag jobTag = getTagByEntityId(id);

        jobTagRepository.delete(jobTag);


    }

    @Override
    public JobTag getTagByEntityId(Long id) {
        return jobTagRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found"));
    }

    @Override
    public Set<JobTag> getTagsByIds(Set<Long> ids) {
        List<JobTag> tags = jobTagRepository.findAllById(ids);
        return new HashSet<>(tags);
    }

    private String generateUniqueSlug(String name) {
        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("[\\s-]", "-");

        if (!jobTagRepository.existsBySlug(base)) {
            return base;
        }

        int counter = 1;
        while (jobTagRepository.existsBySlug(base + "-" + counter)) {
            counter++;
        }
        return base + "-" + counter;
    }
}
