package com.jay.job.service.impl;

import com.jay.job.dto.response.ResumeSkillResponse;
import com.jay.job.mapper.ResumeMapper;
import com.jay.job.model.Resume;
import com.jay.job.model.ResumeSkill;
import com.jay.job.payload.AddResumeSkillRequest;
import com.jay.job.repository.ResumeSkillRepository;
import com.jay.job.service.ResumeService;
import com.jay.job.service.ResumeSkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeSkillServiceImpl implements ResumeSkillService {
    private final ResumeSkillRepository resumeSkillRepository;
    private final ResumeService resumeService;

    @Override
    public ResumeSkillResponse addSkill(Long resumeId, Long candidateId, AddResumeSkillRequest request) {
        Resume resume = resumeService.getResumeEntity(resumeId);
        assertOwner(resume, candidateId);

        ResumeSkill resumeSkill = new ResumeSkill();

        resumeSkill.setResume(resume);
        resumeSkill.setSkillName(request.getSkillName());
        resumeSkill.setProficiencyLevel(request.getProficiencyLevel());
        resumeSkill.setDisplayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0);

        ResumeSkill savedResumeSkill = resumeSkillRepository.save(resumeSkill);

        return ResumeMapper.toResumeSkillResponse(savedResumeSkill);
    }

    @Override
    public List<ResumeSkillResponse> getSkills(Long resumeId) {
        return resumeSkillRepository.findByResume_IdOrderByDisplayOrderAsc(resumeId).stream().map(ResumeMapper::toResumeSkillResponse).toList();
    }

    @Override
    public ResumeSkillResponse updateSkill(Long skillId, Long resumeId, Long candidateId, AddResumeSkillRequest request) {
        ResumeSkill resumeSkill = resumeSkillRepository.findById(skillId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Skill not found"));
        assertOwner(resumeSkill.getResume(), candidateId);

        resumeSkill.setSkillName(request.getSkillName());
        resumeSkill.setProficiencyLevel(request.getProficiencyLevel());
        resumeSkill.setYearOfExperience(request.getYearOfExperience());
        if (request.getDisplayOrder() != null) {
            resumeSkill.setDisplayOrder(request.getDisplayOrder());
        }

        return ResumeMapper.toResumeSkillResponse(resumeSkillRepository.save(resumeSkill));
    }

    @Override
    public void deleteSkill(Long skillId, Long resumeId, Long candidateId) {
        ResumeSkill resumeSkill = resumeSkillRepository.findById(skillId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Skill not found"));
        assertOwner(resumeSkill.getResume(), candidateId);

        resumeSkillRepository.delete(resumeSkill);

    }

    private void assertOwner(Resume resume, Long candidateId) {
        if (!resume.getCandidateId().equals(candidateId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume with this is does not exists");
        }
    }
}
