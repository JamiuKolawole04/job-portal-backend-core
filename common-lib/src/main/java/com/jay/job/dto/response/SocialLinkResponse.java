package com.jay.job.dto.response;

import com.jay.job.domain.SocialPlatform;
import lombok.Data;

@Data
public class SocialLinkResponse {
    private SocialPlatform platform;
    private String url;
}
