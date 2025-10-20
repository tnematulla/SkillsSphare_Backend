package com.SkillsSphere.Payment_Service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {

        @NotNull(message = "Contract ID is required")
        private Long contractId;

        @NotNull(message = "Payer ID is required")
        private Long payerId;

        @NotNull(message = "Payee ID is required")
        private Long payeeId;

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01", inclusive = true, message = "Amount must be positive")
        private BigDecimal amount;

        @NotBlank(message = "Currency is required")
        private String currency;

        // Optional: commission override, otherwise service computes
        private BigDecimal platformCommission;

}
