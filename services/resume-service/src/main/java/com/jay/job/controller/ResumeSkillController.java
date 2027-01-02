package com.jay.job.controller;

import com.jay.job.dto.response.ResumeSkillResponse;
import com.jay.job.payload.AddResumeSkillRequest;
import com.jay.job.service.ResumeSkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/resumes/{resumeId}/skills")
public class ResumeSkillController {
    private final ResumeSkillService resumeSkillService;

    public ResponseEntity<ResumeSkillResponse> addSkill(
            @PathVariable Long resumeId,
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody @Valid AddResumeSkillRequest request
            ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(resumeSkillService.addSkill(resumeId, candidateId, request));
    }
}
