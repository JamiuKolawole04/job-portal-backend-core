package com.jay.job.controller;

import com.jay.job.dto.response.ResumeResponse;
import com.jay.job.payload.CreateResumeRequest;
import com.jay.job.service.ResumeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;

    @PostMapping
    public ResponseEntity<ResumeResponse> createResume(
            @RequestHeader("X-User-Id") Long candidateId,
            @RequestBody @Valid CreateResumeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(resumeService.createResume(candidateId, request));
    }

    @GetMapping("/{resumeId}")
    public ResponseEntity<ResumeResponse> getResumeById(
            @RequestHeader("X-User-Id") Long candidateId,
            @PathVariable Long resumeId
    ) {
        return ResponseEntity.ok(resumeService.getResumeById(resumeId, candidateId));
    }
}
