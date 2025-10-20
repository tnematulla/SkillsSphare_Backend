package com.SkillsSphere.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractResponse {
    private Long id;
    private Long projectId;
    private Long bidId;
    private Long clientId;
    private Long freelancerId;
    private BigDecimal agreedAmount;
    private BigDecimal platformCommission;
    private String status;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}