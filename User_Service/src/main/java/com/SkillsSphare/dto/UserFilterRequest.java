package com.SkillsSphare.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserFilterRequest {
    private String role; // optional filter
    private String name; // partial match
    private String skill; // match one skill

    @Builder.Default
    private Integer page = 0;
    @Builder.Default
    private Integer size = 20;
    private String sortBy;   // e.g., createdAt
    private String sortDir;  // "asc" or "desc"
}