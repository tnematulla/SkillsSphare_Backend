package com.SkillsSphere.Payment_Service.Controller;

import com.SkillsSphere.Payment_Service.dto.PaymentRequest;
import com.SkillsSphere.Payment_Service.dto.PaymentResponse;
import com.SkillsSphere.Payment_Service.dto.PaymentStatusUpdateRequest;
import com.SkillsSphere.Payment_Service.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> create(@Valid @RequestBody PaymentRequest request) {
        log.debug("Creating payment for contractId={} amount={}", request.getContractId(), request.getAmount());
        PaymentResponse created = paymentService.createPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping("/by-contract/{contractId}")
    public ResponseEntity<List<PaymentResponse>> byContract(@PathVariable Long contractId) {
        return ResponseEntity.ok(paymentService.getPaymentsByContract(contractId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<PaymentResponse> updateStatus(@PathVariable Long id,
                                                        @Valid @RequestBody PaymentStatusUpdateRequest req) {
        return ResponseEntity.ok(paymentService.updateStatus(id, req));
    }
}