package com.jay.job.controller;

import com.jay.job.dto.ApiResponse;
import com.jay.job.dto.request.JobRequest;
import com.jay.job.dto.response.JobResponse;
import com.jay.job.payload.JobSearchRequest;
import com.jay.job.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<JobResponse> createJob(
            @RequestHeader("X-User-Id") Long employerId,
            @RequestBody @Valid JobRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobService.createJob(employerId, request));
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<JobResponse> getJobById(@PathVariable Long jobId) {
        return ResponseEntity.ok(jobService.getJobById(jobId));
    }

    @GetMapping
    public ResponseEntity<List<JobResponse>> getJobs(
            @ModelAttribute JobSearchRequest request
            ) {
        return ResponseEntity.ok(jobService.getJobs(request));
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<JobResponse>> getJobsByCompany(@PathVariable Long companyId) {
        return ResponseEntity.ok(jobService.getJobsByCompany(companyId));
    }

    @GetMapping("/admin")
    public ResponseEntity<List<JobResponse>> getAllJobsAdmin() {
        return ResponseEntity.ok(jobService.getAllJobsAdmin());
    }

    @PutMapping("/{jobId}")
    public ResponseEntity<JobResponse> updateJob(
            @RequestHeader("X-User-Id") Long employerId,
            @PathVariable Long jobId,
            @RequestBody @Valid JobRequest request
    ) {
        return ResponseEntity.ok(jobService.updateJob(jobId, employerId, request));
    }

    @PatchMapping("/{jobId}/publish")
    public ResponseEntity<JobResponse> publishJob(
            @PathVariable Long jobId,
            @RequestHeader("X-User-Id") Long employerId) {
        return ResponseEntity.ok(jobService.publishJob(jobId, employerId));
    }

    @PatchMapping("/{jobId}/close")
    public ResponseEntity<JobResponse> closeJob(
            @PathVariable Long jobId,
            @RequestHeader("X-User-Id") Long employerId) {
        return ResponseEntity.ok(jobService.closeJob(jobId, employerId));
    }

    @DeleteMapping("/{jobId}")
    public ResponseEntity<ApiResponse> deleteJob(
            @PathVariable Long jobId,
            @RequestHeader("X-User-Id") Long employerId) {
        jobService.deleteJob(jobId, employerId);

        return ResponseEntity.ok(new ApiResponse("Job deleted successfully.", true));
    }

}
