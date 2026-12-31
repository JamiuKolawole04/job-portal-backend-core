package com.jay.job.service.impl;

import com.jay.job.dto.response.PersonalInfoResponse;
import com.jay.job.dto.response.ResumeResponse;
import com.jay.job.mapper.ResumeMapper;
import com.jay.job.model.PersonalInfo;
import com.jay.job.model.Resume;
import com.jay.job.payload.CreateResumeRequest;
import com.jay.job.repository.ResumeRepository;
import com.jay.job.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;

    @Override
    public ResumeResponse createResume(Long candidateId, CreateResumeRequest request) {
        if (Boolean.TRUE.equals(request.getIsDefault())) {
            resumeRepository.findByCandidateIdAndIsDefaultTrue(candidateId)
                    .ifPresent(existing -> {
                        existing.setIsDefault(false);
                        resumeRepository.save(existing);
                    });
        }

        Resume resume = new Resume();
        resume.setCandidateId(candidateId);
        resume.setTitle(request.getTitle());
        resume.setTemplate(request.getTemplate());
        resume.setVisibility(request.getVisibility());
        resume.setIsDefault(Boolean.TRUE.equals(request.getIsDefault()));

        Resume savedResume = resumeRepository.save(resume);

        return buildFullResponse(savedResume);
    }

    @Override
    public ResumeResponse getResumeById(Long resumeId, Long candidateId) {
        Resume resume = getResumeEntity(resumeId);
        assertOwner(resume, candidateId);

        return buildFullResponse(resume);
    }

    @Override
    public List<ResumeResponse> getMyResumes(Long candidateId) {

        return resumeRepository.findByCandidateIdAndIsActiveTrue(candidateId).stream().map(this::buildFullResponse).toList();
    }

    @Override
    public ResumeResponse updatePersonalInfo(Long resumeId, Long candidateId, PersonalInfoResponse req) {
        Resume resume = getResumeEntity(resumeId);

        assertOwner(resume, candidateId);

        PersonalInfo info = resume.getPersonalInfo();
        if (info == null) info = new PersonalInfo();

        if (req.getFirstName() != null)
            info.setFirstName(req.getFirstName());
        if (req.getLastName() != null)
            info.setLastName(req.getLastName());
        if (req.getHeadline() != null) info.setHeadline(req.getHeadline());
        if (req.getEmail() != null) info.setEmail(req.getEmail());
        if (req.getPhone() != null) info.setPhone(req.getPhone());
        if (req.getCity() != null) info.setCity(req.getCity());
        if (req.getCountry() != null) info.setCountry(req.getCountry());
        if (req.getLinkedinUrl() != null) info.setLinkedinUrl(req.getLinkedinUrl());
        if (req.getGithubUrl() != null) info.setGithubUrl(req.getGithubUrl());
        if (req.getPortfolioUrl() != null) info.setPortfolioUrl(req.getPortfolioUrl());
        if (req.getWebsiteUrl() != null) info.setWebsiteUrl(req.getWebsiteUrl());

        resume.setPersonalInfo(info);
        Resume updated = resumeRepository.save(resume);

        return buildFullResponse(updated);
    }

    @Override
    public ResumeResponse updateSummary(Long resumeId, Long candidateId, String summary) {
        Resume resume = getResumeEntity(resumeId);

        assertOwner(resume, candidateId);

        resume.setSummary(summary);

        Resume updatedResume = resumeRepository.save(resume);

        return buildFullResponse(updatedResume);
    }

    @Override
    public ResumeResponse setDefaultResume(Long resumeId, Long candidateId) {
        Resume resume = getResumeEntity(resumeId);
        assertOwner(resume, candidateId);

        resumeRepository.findByCandidateIdAndIsDefaultTrue(candidateId).ifPresent(existing -> {
            existing.setIsDefault(false);
            resumeRepository.save(existing);
        });

        resume.setIsDefault(true);
        Resume updatedResume = resumeRepository.save(resume);

        return buildFullResponse(updatedResume);
    }

    @Override
    public void deleteResume(Long resumeId, Long candidateId) {
        Resume resume = getResumeEntity(resumeId);
        assertOwner(resume, candidateId);

        resume.setIsActive(false);
        resume.setIsDefault(false);

        resumeRepository.save(resume);

    }

    @Override
    public Resume getResumeEntity(Long resumeId) {

        return resumeRepository.findById(resumeId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume with this id does not exist"));
    }

    private ResumeResponse buildFullResponse(Resume resume) {
        return ResumeMapper.toResumeResponse(resume);
    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume with this id does not exist");
        }
    }
}
