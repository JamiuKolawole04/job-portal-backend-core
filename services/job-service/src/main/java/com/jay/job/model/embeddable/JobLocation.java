package com.jay.job.model.embeddable;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class JobLocation {
    private String address;
    private String city;
    private String country;
    private String state;
    private String zipCode;

}
