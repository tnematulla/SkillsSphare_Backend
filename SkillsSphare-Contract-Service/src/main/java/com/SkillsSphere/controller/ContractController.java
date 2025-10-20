package com.SkillsSphere.controller;

import com.SkillsSphere.dto.ContractRequest;
import com.SkillsSphere.dto.ContractResponse;
import com.SkillsSphere.dto.ContractStatusUpdateRequest;
import com.SkillsSphere.service.ContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contracts")
@RequiredArgsConstructor
@Slf4j
public class ContractController {

    private final ContractService contractService;

    @PostMapping
    public ResponseEntity<ContractResponse> create(@Valid @RequestBody ContractRequest request) {
        ContractResponse created = contractService.createContract(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(contractService.getContractById(id));
    }

    @GetMapping("/by-client/{clientId}")
    public ResponseEntity<List<ContractResponse>> byClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(contractService.getContractsByClient(clientId));
    }

    @GetMapping("/by-freelancer/{freelancerId}")
    public ResponseEntity<List<ContractResponse>> byFreelancer(@PathVariable Long freelancerId) {
        return ResponseEntity.ok(contractService.getContractsByFreelancer(freelancerId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ContractResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody ContractStatusUpdateRequest req) {
        return ResponseEntity.ok(contractService.updateStatus(id, req));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancel(@PathVariable Long id) {
        contractService.cancelContract(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Contract cancelled");
    }
}
