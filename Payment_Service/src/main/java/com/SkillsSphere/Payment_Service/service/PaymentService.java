package com.SkillsSphere.Payment_Service.service;


import com.SkillsSphere.Payment_Service.dto.PaymentRequest;
import com.SkillsSphere.Payment_Service.dto.PaymentResponse;
import com.SkillsSphere.Payment_Service.dto.PaymentStatusUpdateRequest;

import java.util.List;

public interface PaymentService {
    PaymentResponse createPayment(PaymentRequest request);
    PaymentResponse getPaymentById(Long id);
    List<PaymentResponse> getPaymentsByContract(Long contractId);
    PaymentResponse updateStatus(Long id, PaymentStatusUpdateRequest req);
}

