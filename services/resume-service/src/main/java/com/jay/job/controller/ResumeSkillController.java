package com.jay.job.controller;

import com.jay.job.dto.ApiResponse;
import com.jay.job.dto.response.ResumeSkillResponse;
import com.jay.job.payload.AddResumeSkillRequest;
import com.jay.job.service.ResumeSkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/resumes/{resumeId}/skills")
public class ResumeSkillController {
    private final ResumeSkillService resumeSkillService;

    @PostMapping
    public ResponseEntity<ResumeSkillResponse> addSkill(
            @PathVariable Long resumeId,
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody @Valid AddResumeSkillRequest request
            ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(resumeSkillService.addSkill(resumeId, candidateId, request));
    }

    @GetMapping
    public ResponseEntity<List<ResumeSkillResponse>> getSkills(@PathVariable Long resumeId) {
        return ResponseEntity.ok(resumeSkillService.getSkills(resumeId));
    }

    @PutMapping("/{skillId}")
    public ResponseEntity<ResumeSkillResponse> updateSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody @Valid AddResumeSkillRequest request
    ) {
        return ResponseEntity.ok(resumeSkillService.updateSkill(skillId, resumeId,candidateId, request));
    }

    @DeleteMapping("/{skillId}")
    public ResponseEntity<ApiResponse> deleteSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            @RequestHeader("X-User-Id") Long candidateId
    ) {
        ApiResponse apiResponse = new ApiResponse();
        resumeSkillService.deleteSkill(skillId, resumeId, candidateId);

        apiResponse.setMessage("Skill deleted successfully");
        apiResponse.setStatus(true);

        return ResponseEntity.ok(apiResponse);
    }
}
