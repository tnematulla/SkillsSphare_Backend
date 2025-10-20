package com.SkillsSphere.Payment_Service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaymentResponse {
    private Long id;
    private Long contractId;
    private Long payerId;
    private Long payeeId;
    private BigDecimal amount;
    private String currency;
    private String status;
    private BigDecimal platformCommission;
    private String providerTransactionId;
    private LocalDateTime paidAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}