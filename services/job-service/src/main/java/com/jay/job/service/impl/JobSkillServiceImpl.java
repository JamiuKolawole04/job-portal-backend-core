package com.jay.job.service.impl;

import com.jay.job.dto.response.JobSkillResponse;
import com.jay.job.mapper.JobSkillMapper;
import com.jay.job.model.JobSkill;
import com.jay.job.payload.JobSkillRequest;
import com.jay.job.repository.JobSkillRepository;
import com.jay.job.service.JobSkillService;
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
public class JobSkillServiceImpl implements JobSkillService {
    private final JobSkillRepository jobSkillRepository;
    @Override
    public JobSkillResponse createSkill(JobSkillRequest request) {
        if (jobSkillRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Skill name already exists");
        }

        String slug = generateUniqueSlug(request.getName());

        JobSkill skill = JobSkill.builder()
                .name(request.getName())
                .slug(slug)
                .category(request.getCategory())
                .build();

        JobSkill savedSkill = jobSkillRepository.save(skill);
        return JobSkillMapper.toJobSkillResponse(savedSkill);
    }

    @Override
    public List<JobSkillResponse> getAllSkills() {

        return jobSkillRepository.findByActiveTrue().stream().map(JobSkillMapper::toJobSkillResponse).collect(Collectors.toList());
    }

    @Override
    public JobSkillResponse getSkillById(Long id) {
        JobSkill skill = jobSkillRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job skill not found."));
        return JobSkillMapper.toJobSkillResponse(skill);
    }

    @Override
    public JobSkillResponse updateSkill(Long id, JobSkillRequest request) {
        JobSkill skill = jobSkillRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job skill not found."));

        if (!skill.getName().equals(request.getName()) && jobSkillRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Skill name already exists.");
        }

        skill.setName(request.getName());
        skill.setCategory(request.getCategory());
        JobSkill updatedSkill = jobSkillRepository.save(skill);

        return JobSkillMapper.toJobSkillResponse(updatedSkill);
    }

    @Override
    public void deleteSkill(Long id) {
        JobSkill skill = jobSkillRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job skill not found."));

        skill.setActive(false);
        jobSkillRepository.save(skill);
    }

    @Override
    public Set<JobSkill> getSkillsByIds(Set<Long> ids) {
        Set<JobSkill> skills = new HashSet<>(jobSkillRepository.findAllById(ids));
        return skills;
    }

    private String generateUniqueSlug(String name) {
        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("[\\s-]", "-");

        if (!jobSkillRepository.existsBySlug(base)) {
            return base;
        }

        int counter = 1;
        while (jobSkillRepository.existsBySlug(base + "-" + counter)) {
            counter++;
        }
        return base + "-" + counter;
    }
}
