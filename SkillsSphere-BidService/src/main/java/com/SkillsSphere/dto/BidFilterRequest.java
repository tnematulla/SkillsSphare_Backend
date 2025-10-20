package com.SkillsSphere.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BidFilterRequest {

    private Long projectId;
    private Long freelancerId;

    // Optional filter for bid status (PENDING, ACCEPTED, etc.)
    private String status;

    @Builder.Default
    private Integer page = 0;

    @Builder.Default
    private Integer size = 20;

    private String sortBy;   // e.g., "createdAt"
    private String sortDir;  // "asc" or "desc"
}