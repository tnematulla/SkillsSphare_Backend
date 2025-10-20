package com.SkillsSphere.mapper;

import com.SkillsSphere.dto.BidRequest;
import com.SkillsSphere.dto.BidResponse;
import com.SkillsSphere.model.Bid;
import org.springframework.stereotype.Component;

import java.util.StringJoiner;
import java.util.Arrays;

    @Component
    public class BidMapper {

        // Convert DTO to Entity
        public Bid toEntity(BidRequest dto) {
            return Bid.builder()
                    .projectId(dto.getProjectId())
                    .freelancerId(dto.getFreelancerId())
                    .amount(dto.getAmount())
                    .currency(dto.getCurrency())
                    .proposal(dto.getProposal())
                    .deliveryDays(dto.getDeliveryDays())
                    .attachmentUrls(dto.getAttachmentUrls() != null
                            ? String.join(",", dto.getAttachmentUrls())
                            : null)
                    .build();
        }

        // Convert Entity to DTO
        public BidResponse toDTO(Bid bid) {
            return BidResponse.builder()
                    .id(bid.getId())
                    .projectId(bid.getProjectId())
                    .freelancerId(bid.getFreelancerId())
                    .amount(bid.getAmount())
                    .currency(bid.getCurrency())
                    .proposal(bid.getProposal())
                    .deliveryDays(bid.getDeliveryDays())
                    .status(bid.getStatus().name())
                    .expiresAt(bid.getExpiresAt())
                    .createdAt(bid.getCreatedAt())
                    .updatedAt(bid.getUpdatedAt())
                    .attachmentUrls(bid.getAttachmentUrls() != null
                            ? Arrays.asList(bid.getAttachmentUrls().split(","))
                            : null)
                    .build();

    }

}
