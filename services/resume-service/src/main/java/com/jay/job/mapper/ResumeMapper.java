package com.jay.job.mapper;

import com.jay.job.dto.response.PersonalInfoResponse;
import com.jay.job.dto.response.ResumeResponse;
import com.jay.job.dto.response.ResumeSkillResponse;
import com.jay.job.model.PersonalInfo;
import com.jay.job.model.Resume;
import com.jay.job.model.ResumeSkill;

public class ResumeMapper {
    public static PersonalInfoResponse toPersonalInfoResponse(PersonalInfo personalInfo) {
        PersonalInfoResponse personalInfoResponse = new PersonalInfoResponse();

        personalInfoResponse.setFirstName(personalInfo.getFirstName());
        personalInfoResponse.setLastName(personalInfo.getLastName());
        personalInfoResponse.setEmail(personalInfo.getEmail());
        personalInfoResponse.setPhone(personalInfo.getPhone());
        personalInfoResponse.setHeadline(personalInfo.getHeadline());
        personalInfoResponse.setCountry(personalInfo.getCountry());
        personalInfoResponse.setCity(personalInfo.getCity());
        personalInfoResponse.setGithubUrl(personalInfo.getGithubUrl());
        personalInfoResponse.setLinkedinUrl(personalInfo.getLinkedinUrl());
        personalInfoResponse.setPortfolioUrl(personalInfo.getPortfolioUrl());
        personalInfoResponse.setWebsiteUrl(personalInfo.getWebsiteUrl());

        return personalInfoResponse;
    }


    public static ResumeResponse toResumeResponse(Resume resume) {
        if (resume == null) {
            return  null;
        }
        ResumeResponse resumeResponse = new ResumeResponse();

        resumeResponse.setId(resume.getId());
        resumeResponse.setCandidateId(resume.getCandidateId());
        resumeResponse.setTitle(resume.getTitle());
        resumeResponse.setTemplate(resume.getTemplate());
        resumeResponse.setVisibility(resume.getVisibility());
        resumeResponse.setIsDefault(resume.getIsDefault());
        resumeResponse.setPersonalInfo(ResumeMapper.toPersonalInfoResponse(resume.getPersonalInfo()));
        resumeResponse.setSummary(resume.getSummary());
        resumeResponse.setCompletionScore(resume.getCompletionScore());
        resumeResponse.setIsActive(resume.getIsActive());
        resumeResponse.setCreatedAt(resume.getCreatedAt());
        resumeResponse.setUpdatedAt(resume.getUpdatedAt());

        return resumeResponse;
    }

    public static ResumeSkillResponse toResumeSkillResponse(ResumeSkill resumeSkill) {
        if (resumeSkill == null) {
            return null;
        }
        ResumeSkillResponse resumeSkillResponse = new ResumeSkillResponse();
        resumeSkillResponse.setId(resumeSkill.getId());
        resumeSkillResponse.setSkillName(resumeSkill.getSkillName());
        resumeSkillResponse.setProficiencyLevel(resumeSkill.getProficiencyLevel());
        resumeSkillResponse.setYearOfExperience(resumeSkill.getYearOfExperience());
        resumeSkillResponse.setDisplayOrder(resumeSkill.getDisplayOrder());

        return resumeSkillResponse;
    }
}
