package com.SkillsSphere.mapper;



import com.SkillsSphere.dto.*;
import com.SkillsSphere.model.Contract;
import org.springframework.stereotype.Component;

@Component
public class ContractMapper {

    public Contract toEntity(ContractRequest req) {
        return Contract.builder()
                .projectId(req.getProjectId())
                .bidId(req.getBidId())
                .clientId(req.getClientId())
                .freelancerId(req.getFreelancerId())
                .agreedAmount(req.getAgreedAmount())
                .platformCommission(req.getPlatformCommission())
                .build();
    }

    public ContractResponse toResponse(Contract c) {
        return ContractResponse.builder()
                .id(c.getId())
                .projectId(c.getProjectId())
                .bidId(c.getBidId())
                .clientId(c.getClientId())
                .freelancerId(c.getFreelancerId())
                .agreedAmount(c.getAgreedAmount())
                .platformCommission(c.getPlatformCommission())
                .status(c.getStatus().name())
                .startedAt(c.getStartedAt())
                .completedAt(c.getCompletedAt())
                .createdAt(c.getCreatedAt())
                .updatedAt(c.getUpdatedAt())
                .build();
    }
}
