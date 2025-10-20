package com.SkillsSphere.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractRequest {

    @NotNull(message = "Project ID is required")
    private Long projectId;

    @NotNull(message = "Bid ID is required")
    private Long bidId;

    @NotNull(message = "Client ID is required")
    private Long clientId;

    @NotNull(message = "Freelancer ID is required")
    private Long freelancerId;

    @NotNull(message = "Agreed amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Agreed amount must be positive")
    private BigDecimal agreedAmount;

    // Optional: platform commission can be passed or computed later
    private BigDecimal platformCommission;
}