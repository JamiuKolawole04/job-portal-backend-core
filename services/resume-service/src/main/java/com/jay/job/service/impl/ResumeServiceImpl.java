package com.jay.job.service.impl;

import com.jay.job.dto.response.PersonalInfo;
import com.jay.job.dto.response.ResumeResponse;
import com.jay.job.model.Resume;
import com.jay.job.payload.CreateResumeRequest;
import com.jay.job.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {
    @Override
    public ResumeResponse createResume(Long candidateId, CreateResumeRequest request) {
        return null;
    }

    @Override
    public ResumeResponse getResumeById(Long resumeId, Long candidateId) {
        return null;
    }

    @Override
    public List<ResumeResponse> getMyResumes(Long candidateId) {
        return List.of();
    }

    @Override
    public ResumeResponse updatePersonalInfo(Long resumeId, Long candidateId, PersonalInfo req) {
        return null;
    }

    @Override
    public ResumeResponse updateSummary(Long resumeId, Long candidateId, String summary) {
        return null;
    }

    @Override
    public ResumeResponse setDefaultResume(Long resumeId, Long candidateId) {
        return null;
    }

    @Override
    public void deleteResume(Long resumeId, Long candidateId) {

    }

    @Override
    public Resume getResumeEntity(Long resumeId) {
        return null;
    }
}
