package com.SkillsSphare.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectResponse {
    private Long id;
    private String title;
    private String description;
    private BigDecimal budget;
    private Long clientId;
    private LocalDateTime deadline;
    private String category;
    private boolean isActive;
    private boolean isApproved;
    private boolean isCompleted;
    private int totalBids;
    private LocalDateTime createdAt;
}
