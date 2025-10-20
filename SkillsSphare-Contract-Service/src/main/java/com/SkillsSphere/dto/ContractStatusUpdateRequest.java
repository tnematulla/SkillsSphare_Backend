package com.SkillsSphere.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContractStatusUpdateRequest {

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "CREATED|ACTIVE|COMPLETED|CANCELLED", message = "Invalid status")
    private String status;
}