package com.jay.job.service.impl;

import com.jay.job.dto.response.WorkExperienceResponse;
import com.jay.job.mapper.WorkExperienceMapper;
import com.jay.job.model.Resume;
import com.jay.job.model.WorkExperience;
import com.jay.job.payload.AddWorkExperienceRequest;
import com.jay.job.repository.WorkExperienceRepository;
import com.jay.job.service.ResumeService;
import com.jay.job.service.WorkExperienceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkExperienceServiceImpl implements WorkExperienceService {
    private final WorkExperienceRepository workExperienceRepository;
    private final ResumeService resumeService;

    @Override
    public WorkExperienceResponse addWorkExperience(Long resumeId, Long candidateId, AddWorkExperienceRequest request) {
        Resume resume = resumeService.getResumeEntity(resumeId);

        assertOwner(resume, candidateId);

        WorkExperience workExperience = new WorkExperience();

        workExperience.setResume(resume);
        workExperience.setCompanyName(request.getCompanyName());
        workExperience.setCompanyLogoUrl(request.getCompanyLogoUrl());
        workExperience.setJobTitle(request.getJobTitle());
        workExperience.setEmploymentType(request.getEmploymentType());
        workExperience.setLocation(request.getLocation());
        workExperience.setStartDate(request.getStartDate());
        workExperience.setEndDate(request.getEndDate());
        workExperience.setIsCurrentJob(Boolean.TRUE.equals(request.getIsCurrentJob()));
        workExperience.setDescription(request.getDescription());
        workExperience.setTechnologies(request.getTechnologies() != null ? request.getTechnologies() : List.of());
        workExperience.setDisplayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0);

        WorkExperience savedExperience = workExperienceRepository.save(workExperience);

        return WorkExperienceMapper.toWorkExperienceResponse(savedExperience);
    }

    @Override
    public List<WorkExperienceResponse> getWorkExperiences(Long resumeId) {
        return workExperienceRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId).stream().map(WorkExperienceMapper::toWorkExperienceResponse).toList();
    }

    @Override
    public WorkExperienceResponse updateWorkExperience(Long resumeId, Long candidateId, Long workExperienceId, AddWorkExperienceRequest request) {
        WorkExperience workExperience = getWorkExperienceEntity(workExperienceId);
        assertOwner(workExperience.getResume(), candidateId);

        workExperience.setCompanyName(request.getCompanyName());
        workExperience.setCompanyLogoUrl(request.getCompanyLogoUrl());
        workExperience.setJobTitle(request.getJobTitle());
        workExperience.setEmploymentType(request.getEmploymentType());
        workExperience.setLocation(request.getLocation());
        workExperience.setStartDate(request.getStartDate());
        workExperience.setEndDate(request.getEndDate());
        workExperience.setIsCurrentJob(Boolean.TRUE.equals(request.getIsCurrentJob()));
        workExperience.setDescription(request.getDescription());
        if (request.getTechnologies() != null) workExperience.setTechnologies(request.getTechnologies());
        if (request.getDisplayOrder() != null) workExperience.setDisplayOrder(request.getDisplayOrder());

        WorkExperience updatedExperience = workExperienceRepository.save(workExperience);

        return WorkExperienceMapper.toWorkExperienceResponse(updatedExperience);
    }

    @Override
    public void deleteWorkExperience(Long resumeId, Long workExperienceId, Long candidateId) {
        WorkExperience workExperience = getWorkExperienceEntity(workExperienceId);
        assertOwner(workExperience.getResume(), candidateId);
        workExperienceRepository.delete(workExperience);

    }

    @Override
    public WorkExperience getWorkExperienceEntity(Long workExperienceId) {
        return workExperienceRepository.findById(workExperienceId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Work experience not found."));
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume with this is does not exists");
        }
    }
}
