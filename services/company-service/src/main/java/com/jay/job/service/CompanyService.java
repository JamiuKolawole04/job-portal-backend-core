package com.jay.job.service;

import com.jay.job.domain.CompanyStatus;
import com.jay.job.domain.CompanyType;
import com.jay.job.domain.IndustryType;
import com.jay.job.dto.request.CompanyRequest;
import com.jay.job.dto.response.CompanyResponse;
import com.jay.job.model.Company;

import java.util.List;

public interface CompanyService {
    CompanyResponse createCompany(Long ownerId, CompanyRequest request);
    CompanyResponse getCompanyById(Long id);
    CompanyResponse getMyCompany(Long ownerId);
    List<CompanyResponse> getAllCompanies(CompanyType companyType,
                                          IndustryType industryType,
                                          CompanyStatus companyStatus);
    CompanyResponse updateCompany(Long companyId, Long ownerId, CompanyRequest request);
    CompanyResponse verifyCompany(Long companyId);
    void deleteCompany(Long companyId, Long ownerId);
    CompanyResponse deactivateCompany(Long companyId);

    Company getCompanyEntityById(Long id);
}
