package com.SkillsSphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BidStatusUpdateRequest {

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "PENDING|ACCEPTED|REJECTED|WITHDRAWN", message = "Status must be one of PENDING, ACCEPTED, REJECTED, WITHDRAWN")
    private String status;

    @Size(max = 500, message = "Reason should not exceed 500 characters")
    private String reason; // Optional reason for rejection/withdraw
}