package com.jay.job.model;

import com.jay.job.domain.SocialPlatform;
import jakarta.persistence.Embeddable;
import lombok.*;

@Builder
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class SocialLink {
    private SocialPlatform socialPlatform;

    private String url;
}
