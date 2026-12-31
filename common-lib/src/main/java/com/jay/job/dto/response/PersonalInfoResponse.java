package com.jay.job.dto.response;

import lombok.Data;

@Data
public class PersonalInfoResponse {
    private String firstName;
    private String lastName;
    private String headline;
    private String email;
    private String phone;
    private String city;
    private String country;
    private String linkedinUrl;
    private String githubUrl;
    private String portfolioUrl;
    private String websiteUrl;
}
