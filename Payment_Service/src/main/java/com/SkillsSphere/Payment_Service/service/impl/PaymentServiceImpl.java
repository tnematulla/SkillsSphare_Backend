package com.SkillsSphere.Payment_Service.service.impl;

import com.SkillsSphere.Payment_Service.dao.PaymentDao;
import com.SkillsSphere.Payment_Service.dto.PaymentRequest;
import com.SkillsSphere.Payment_Service.dto.PaymentResponse;
import com.SkillsSphere.Payment_Service.dto.PaymentStatusUpdateRequest;
import com.SkillsSphere.Payment_Service.exception.ResourceNotFoundException;
import com.SkillsSphere.Payment_Service.mapper.PaymentMapper;
import com.SkillsSphere.Payment_Service.model.Payment;
import com.SkillsSphere.Payment_Service.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentDao paymentDao;
    private final PaymentMapper paymentMapper;

    // Example commission rate if not provided: 10%
    private static final double DEFAULT_COMMISSION_RATE = 0.10;

    @Override
    public PaymentResponse createPayment(PaymentRequest req) {
        Payment payment = paymentMapper.toEntity(req);

        // Compute commission if not provided
        if (payment.getPlatformCommission() == null) {
            BigDecimal commission = payment.getAmount()
                    .multiply(BigDecimal.valueOf(DEFAULT_COMMISSION_RATE));
            payment.setPlatformCommission(commission);
        }

        // Simulate provider transaction id
        payment.setProviderTransactionId("DUMMY_TXN_" + System.currentTimeMillis());

        // For dummy flow, mark as SUCCESS immediately and set paidAt
        payment.setStatus(Payment.PaymentStatus.SUCCESS);
        payment.setPaidAt(LocalDateTime.now());

        Payment saved = paymentDao.save(payment);
        return paymentMapper.toResponse(saved);
    }

    @Override
    public PaymentResponse getPaymentById(Long id) {
        Payment p = paymentDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        return paymentMapper.toResponse(p);
    }

    @Override
    public List<PaymentResponse> getPaymentsByContract(Long contractId) {
        return paymentDao.findByContractId(contractId).stream()
                .map(paymentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PaymentResponse updateStatus(Long id, PaymentStatusUpdateRequest req) {
        Payment payment = paymentDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        try {
            Payment.PaymentStatus newStatus = Payment.PaymentStatus.valueOf(req.getStatus());
            payment.setStatus(newStatus);
            if (newStatus == Payment.PaymentStatus.SUCCESS) {
                payment.setPaidAt(LocalDateTime.now());
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid payment status: " + req.getStatus());
        }
        Payment updated = paymentDao.save(payment);
        return paymentMapper.toResponse(updated);
    }
}
