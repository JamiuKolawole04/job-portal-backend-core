package com.jay.job.controller;


import com.jay.job.domain.CompanyStatus;
import com.jay.job.domain.CompanyType;
import com.jay.job.domain.IndustryType;
import com.jay.job.dto.ApiResponse;
import com.jay.job.dto.request.CompanyRequest;
import com.jay.job.dto.response.CompanyResponse;
import com.jay.job.service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService companyService;



    @PostMapping
    public ResponseEntity<CompanyResponse> createCompany(
                                                         @RequestHeader("X-User-Id") Long ownerId,
                                                         @RequestBody @Valid CompanyRequest request) {
        CompanyResponse company = companyService.createCompany(ownerId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(company);
    }

    @GetMapping("/{companyId}")
    public ResponseEntity<CompanyResponse> getCompanyById(@PathVariable Long companyId) {
        CompanyResponse company = companyService.getCompanyById(companyId);

        return ResponseEntity.ok(company);
    }

    @GetMapping("/my")
    public ResponseEntity<CompanyResponse> getMyCompany(@RequestHeader("X-User-Id") Long ownerId) {
        CompanyResponse company = companyService.getMyCompany(ownerId);

        return ResponseEntity.ok(company);
    }

    @GetMapping
    public ResponseEntity<List<CompanyResponse>> getAllCompanies(
            @RequestParam(required = false) CompanyType companyType,
            @RequestParam(required = false)IndustryType industryType,
            @RequestParam(required = false)CompanyStatus status
            ) {
        List<CompanyResponse> companies = companyService.getAllCompanies(companyType, industryType, status);

        return ResponseEntity.ok(companies);
    }

    @PutMapping("/{companyId}")
    public ResponseEntity<CompanyResponse> updateCompany(
            @PathVariable Long companyId,
            @RequestHeader("X-User-id") Long ownerId,
            @RequestBody @Valid CompanyRequest companyRequest
    ) {
        CompanyResponse company = companyService.updateCompany(companyId, ownerId, companyRequest);

        return ResponseEntity.ok(company);
    }

    @PatchMapping("/{companyId}/verify")
    public ResponseEntity<CompanyResponse> verifyCompany(@PathVariable Long companyId) {
        CompanyResponse company = companyService.verifyCompany(companyId);

        return ResponseEntity.ok(company);
    }

    @DeleteMapping("/{companyId}")
    public ResponseEntity<ApiResponse> deleteCompany(@PathVariable Long companyId, @RequestHeader("X-User-Id") Long ownerId) {
         companyService.deleteCompany(companyId, ownerId);

        return ResponseEntity.ok(new ApiResponse("Company deleted successfully", true));
    }

    @PatchMapping("/{companyId}/deactivate")
    public ResponseEntity<CompanyResponse> deactivateCompany(@PathVariable Long companyId) {
        CompanyResponse company = companyService.deactivateCompany(companyId);

        return ResponseEntity.ok(company);
    }
}
