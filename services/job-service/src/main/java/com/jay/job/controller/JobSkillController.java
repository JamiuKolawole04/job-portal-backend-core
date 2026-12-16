package com.jay.job.controller;

import com.jay.job.dto.ApiResponse;
import com.jay.job.dto.response.JobSkillResponse;
import com.jay.job.payload.JobSkillRequest;
import com.jay.job.service.JobSkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/job-skills")
public class JobSkillController {
    private final JobSkillService jobSkillService;

    @PostMapping
    public ResponseEntity<JobSkillResponse> createSkill(@RequestBody @Valid JobSkillRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobSkillService.createSkill(request));
    }

    @GetMapping
    public ResponseEntity<List<JobSkillResponse>> getAllSkills() {
        return ResponseEntity.ok(jobSkillService.getAllSkills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobSkillResponse> getSkillById(@PathVariable Long id)   {
        JobSkillResponse jobSkill = jobSkillService.getSkillById(id);

        return  ResponseEntity.ok(jobSkill);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<JobSkillResponse> updateSkill(@PathVariable Long id,
                                                        @RequestBody JobSkillRequest request
                                                        ) {
        JobSkillResponse updatedJobSkill = jobSkillService.updateSkill(id, request);

        return ResponseEntity.ok(updatedJobSkill);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<ApiResponse> deleteSkill(@PathVariable Long id) {
        jobSkillService.deleteSkill(id);

        return ResponseEntity.ok(new ApiResponse("Job skill deleted successfully", true));
    }
}
