package com.SkillsSphare.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Project title is required")
    @Size(max = 100, message = "Title must be under 100 characters")
    private String title;

    @NotBlank(message = "Project description is required")
    @Size(min = 20, message = "Description must be at least 20 characters")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "Budget is required")
    @DecimalMin(value = "1.0", message = "Budget must be greater than 0")
    private BigDecimal budget;

    @NotNull(message = "Client ID is required")
    private Long clientId;

    @NotNull(message = "Deadline is required")
    @Future(message = "Deadline must be a future date")
    private LocalDateTime deadline;

    @NotBlank(message = "Project category is required")
    @Size(max = 50, message = "Category must be under 50 characters")
    private String category;

    @Builder.Default
    private boolean isActive = true;

    @Builder.Default
    private boolean isApproved = false;

    @Builder.Default
    private boolean isCompleted = false;

    @Builder.Default
    @Min(value = 0, message = "Total bids cannot be negative")
    private int totalBids = 0;

    @PastOrPresent(message = "Created date can't be in the future")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}