package com.jay.job.mapper;

import com.jay.job.dto.response.CompanyResponse;
import com.jay.job.dto.response.SocialLinkResponse;
import com.jay.job.model.Company;
import com.jay.job.model.SocialLink;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class CompanyMapper {
    public static SocialLinkResponse toSocialLinkResponse(SocialLink socialLink) {
        SocialLinkResponse socialLinkResponse = new SocialLinkResponse();
        socialLinkResponse.setPlatform(socialLink.getPlatform());
        socialLinkResponse.setUrl(socialLink.getUrl());

        return socialLinkResponse;
    }

    public static CompanyResponse toResponse(Company company) {
        List<SocialLinkResponse> socialLinks = company.getSocialLinks() == null
                ? Collections.emptyList()
                : company.getSocialLinks().stream()
                        .map(CompanyMapper::toSocialLinkResponse)
                        .collect(Collectors.toList());

        CompanyResponse companyResponse = new CompanyResponse();
        companyResponse.setId(company.getId());
        companyResponse.setName(company.getName());
        companyResponse.setSlug(company.getSlug());
        companyResponse.setTagline(company.getTagline());
        companyResponse.setDescription(company.getDescription());
        companyResponse.setLogoUrl(company.getLogoUrl());
        companyResponse.setCoverImageUrl(company.getCoverImageUrl());
        companyResponse.setWebsite(company.getWebsite());
        companyResponse.setEmail(company.getEmail());
        companyResponse.setPhone(company.getPhone());
        companyResponse.setFoundedYear(company.getFoundedYear());
        companyResponse.setCompanySize(company.getCompanySize());
        companyResponse.setCompanyType(company.getCompanyType());
        companyResponse.setIndustryType(company.getIndustryType());
        companyResponse.setIsVerified(company.getIsVerified());
        companyResponse.setStatus(company.getStatus());
        companyResponse.setActive(company.getActive());
        companyResponse.setOwnerId(company.getOwnerId());
        companyResponse.setSocialLinks(socialLinks);
        companyResponse.setCreatedAt(company.getCreatedAt());
        companyResponse.setUpdatedAt(company.getUpdatedAt());
        companyResponse.setVerifiedAt(company.getVerifiedAt());

        return companyResponse;
    }
}
