package com.SkillsSphere.dto;



import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BidResponse {
    private Long id;
    private Long projectId;
    private Long freelancerId;
    private BigDecimal amount;
    private String currency;
    private String proposal;
    private Integer deliveryDays;
    private String coverLetter;
    private List<String> attachmentUrls;
    private String status; // PENDING, ACCEPTED, etc.
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
