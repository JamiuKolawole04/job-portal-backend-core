package com.jay.job.controller;


import com.jay.job.dto.ApiResponse;
import com.jay.job.dto.response.JobCategoryResponse;
import com.jay.job.payload.JobCategoryRequest;
import com.jay.job.service.JobCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/job-categories")
public class JobCategoryController {
    private final JobCategoryService jobCategoryService;

    @PostMapping
    public ResponseEntity<JobCategoryResponse> createJobCategory(@RequestBody @Valid JobCategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobCategoryService.createJobCategory(request));
    }

    @GetMapping
    public ResponseEntity<List<JobCategoryResponse>> getAllJobCategories() {
        return ResponseEntity.ok(jobCategoryService.getAllJobCategories());
    }

    @GetMapping("/{jobCategoryId}")
    public ResponseEntity<JobCategoryResponse> getJobCategoryById(@PathVariable Long jobCategoryId) {
        return ResponseEntity.ok(jobCategoryService.getJobCategoryById(jobCategoryId));
    }

    @PutMapping("/{jobCategoryId}")
    public ResponseEntity<JobCategoryResponse> updateJobCategory(
            @PathVariable Long jobCategoryId,
            @RequestBody JobCategoryRequest request
            ) {
        return ResponseEntity.ok(jobCategoryService.updateJobCategory(jobCategoryId, request));
    }

    @DeleteMapping("/{jobCategoryId}")
    public ResponseEntity<ApiResponse> deleteJobCategory(@PathVariable Long jobCategoryId) {
        jobCategoryService.deleteJobCategory(jobCategoryId);
        return ResponseEntity.ok(new ApiResponse("Job category deleted successfully", true));
    }
}
