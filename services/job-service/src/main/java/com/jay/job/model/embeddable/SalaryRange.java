package com.jay.job.model.embeddable;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.math.BigDecimal;

@Embeddable
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class SalaryRange {
    private BigDecimal minimumSalary;
    private BigDecimal maximumSalary;
}
