package com.jay.job.service.impl;

import com.jay.job.domain.CompanyStatus;
import com.jay.job.domain.CompanyType;
import com.jay.job.domain.IndustryType;
import com.jay.job.dto.request.CompanyRequest;
import com.jay.job.dto.response.CompanyResponse;
import com.jay.job.dto.response.SocialLinkResponse;
import com.jay.job.mapper.CompanyMapper;
import com.jay.job.model.Company;
import com.jay.job.model.SocialLink;
import com.jay.job.repository.CompanyRepository;
import com.jay.job.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;

    @Override
    public CompanyResponse createCompany(Long ownerId, CompanyRequest request) {
        if (companyRepository.existsByOwnerId(ownerId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You already have a company registered. Only one company per account is allowed.");
        }

        if (companyRepository.existsByName(request.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Company already exists. Please choose a different name.");
        }

        if (request.getRegistrationNumber() != null && companyRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Company already exists. Please choose a different registration number");
        }

        String slug =  generateUniqueSlug(request.getName());

        Company company = Company.builder()
                .name(request.getName())
                .slug(slug)
                .tagline(request.getTagline())
                .description(request.getDescription())
                .logoUrl(request.getLogoUrl())
                .coverImageUrl(request.getCoverImageUrl())
                .website(request.getWebsite())
                .email(request.getEmail())
                .phone(request.getPhone())
                .foundedYear(request.getFoundedYear())
                .companySize(request.getCompanySize())
                .companyType(request.getCompanyType())
                .industryType(request.getIndustryType())
                .registrationNumber(request.getRegistrationNumber())
                .ownerId(ownerId)
                .status(CompanyStatus.PENDING_VERIFICATION)
                .active(true)
                .socialLinks(mapSocialLinks(request.getSocialLinks()))
                .build();

        Company savedCompany = companyRepository.save(company);

        return CompanyMapper.toResponse(savedCompany);
    }

    private List<SocialLink> mapSocialLinks(List<SocialLinkResponse> socialLinks) {
        if (socialLinks == null || socialLinks.isEmpty()) {
            return new ArrayList<>();
        }

        return socialLinks.stream()
                .map(link -> SocialLink.builder()
                        .socialPlatform(link.getSocialPlatform())
                        .url(link.getUrl())
                        .build())
                .collect(Collectors.toList());
    }

    private String generateUniqueSlug(String name) {
        String base = name.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("[\\s-]", "-");

        if (!companyRepository.existsBySlug(base)) {
            return base;
        }

        int counter = 1;
        while (companyRepository.existsBySlug(base + "-" + counter)) {
            counter++;
        }
        return base + "-" + counter;
    }

    @Override
    public CompanyResponse getCompanyById(Long id) {
         Company company = companyRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company with this is does not exist."));
        return CompanyMapper.toResponse(company);
    }

    @Override
    public CompanyResponse getMyCompany(Long ownerId) {
       Company company = companyRepository.findByOwnerId(ownerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Company does not exist"));

        return CompanyMapper.toResponse(company);
    }

    @Override
    public List<CompanyResponse> getAllCompanies(CompanyType companyType, IndustryType industryType, CompanyStatus companyStatus) {
        return List.of();
    }

    @Override
    public CompanyResponse updateCompany(Long companyId, Long ownerId, CompanyRequest request) {
        return null;
    }

    @Override
    public CompanyResponse verifyCompany(Long companyId) {
        return null;
    }

    @Override
    public void deleteCompany(Long companyId) {

    }

    @Override
    public CompanyResponse deactivateCompany(Long companyId) {
        return null;
    }

    @Override
    public Company getCompanyEntityById(Long id) {
        return null;
    }
}
