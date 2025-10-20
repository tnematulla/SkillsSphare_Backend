package com.SkillsSphere.Payment_Service.mapper;

import com.SkillsSphere.Payment_Service.dto.PaymentRequest;
import com.SkillsSphere.Payment_Service.dto.PaymentResponse;
import com.SkillsSphere.Payment_Service.model.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    public Payment toEntity(PaymentRequest req) {
        return Payment.builder()
                .contractId(req.getContractId())
                .payerId(req.getPayerId())
                .payeeId(req.getPayeeId())
                .amount(req.getAmount())
                .currency(req.getCurrency())
                .platformCommission(req.getPlatformCommission())
                .build();
    }

    public PaymentResponse toResponse(Payment p) {
        return PaymentResponse.builder()
                .id(p.getId())
                .contractId(p.getContractId())
                .payerId(p.getPayerId())
                .payeeId(p.getPayeeId())
                .amount(p.getAmount())
                .currency(p.getCurrency())
                .status(p.getStatus().name())
                .platformCommission(p.getPlatformCommission())
                .providerTransactionId(p.getProviderTransactionId())
                .paidAt(p.getPaidAt())
                .createdAt(p.getCreatedAt())
                .updatedAt(p.getUpdatedAt())
                .build();
    }
}
