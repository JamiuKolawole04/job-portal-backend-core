package com.jay.job.controller;

import com.jay.job.dto.response.JobTagResponse;
import com.jay.job.payload.JobTagRequest;
import com.jay.job.service.JobTagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping
@RestController
@RequiredArgsConstructor
public class JobTagController {
    private final JobTagService jobTagService;

    public ResponseEntity<JobTagResponse> createTag(@RequestBody @Valid JobTagRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobTagService.createTag(request));
    }
}
