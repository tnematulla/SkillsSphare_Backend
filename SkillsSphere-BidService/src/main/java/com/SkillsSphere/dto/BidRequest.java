package com.SkillsSphere.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BidRequest {
    @NotNull(message = "Project ID is required")
    private Long projectId;

    @NotNull(message = "Freelancer ID is required")
    private Long freelancerId;

    @NotNull(message = "Bid amount is required")
    @DecimalMin(value = "1.0", message = "Bid amount must be at least 1.0")
    private BigDecimal amount;

    @Size(max = 10, message = "Currency code max 10 characters")
    private String currency; // e.g., "USD", "INR"

    @Size(max = 500, message = "Proposal too long")
    private String proposal;

    @Min(value = 0, message = "Delivery days cannot be negative")
    private Integer deliveryDays;

    private LocalDate preferredStartDate; // optional

    @Size(max = 300, message = "Cover letter too long")
    private String coverLetter; // optional extra summary

    private String clientRequestId; // idempotency key to avoid duplicate submissions

    // Attachment references; actual storage elsewhere (S3 etc.)
    private java.util.List<@Size(max = 1024) String> attachmentUrls;
}
