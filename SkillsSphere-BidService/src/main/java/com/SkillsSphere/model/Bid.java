package com.SkillsSphere.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


@Entity
@Table(name = "bids")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bid {

    public enum Status { PENDING, ACCEPTED, REJECTED, WITHDRAWN }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long projectId;

    @NotNull
    private Long freelancerId;

    @NotNull
    @DecimalMin(value = "1.0", message = "Bid amount must be positive")
    private BigDecimal amount;

    @Size(max = 10)
    private String currency;

    @Size(max = 500)
    private String proposal;

    @Min(value = 0, message = "Delivery days cannot be negative")
    private Integer deliveryDays;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Status status = Status.PENDING;

    private LocalDateTime expiresAt;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Version
    private Long version;

    @Builder.Default
    private boolean isActive = true;

    @Column(name = "attachment_urls", columnDefinition = "TEXT")
    private String attachmentUrls;

    @PrePersist
    protected void ensureExpiry() {
        if (this.expiresAt == null) {
            this.expiresAt = LocalDateTime.now().plusDays(7);
        }
    }

    public List<String> getAttachmentUrlList() {
        if (attachmentUrls == null || attachmentUrls.isBlank()) return Collections.emptyList();
        return Arrays.stream(attachmentUrls.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    public void setAttachmentUrlList(List<String> urls) {
        this.attachmentUrls = String.join(",", urls);
    }

}
