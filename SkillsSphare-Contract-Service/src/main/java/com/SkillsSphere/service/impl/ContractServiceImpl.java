package com.SkillsSphere.service.impl;

import com.SkillsSphere.dao.ContractDao;
import com.SkillsSphere.dto.ContractRequest;
import com.SkillsSphere.dto.ContractResponse;
import com.SkillsSphere.dto.ContractStatusUpdateRequest;
import com.SkillsSphere.exception.ResourceNotFoundException;
import com.SkillsSphere.mapper.ContractMapper;
import com.SkillsSphere.model.Contract;
import com.SkillsSphere.service.ContractService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {
    private final ContractDao contractDao;
    private final ContractMapper contractMapper;

    @Override
    public ContractResponse createContract(ContractRequest request) {
        Contract contract = contractMapper.toEntity(request);
        // business: set start time when moving to ACTIVE later
        Contract saved = contractDao.save(contract);
        return contractMapper.toResponse(saved);
    }

    @Override
    public ContractResponse getContractById(Long id) {
        Contract c = contractDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found with id: " + id));
        return contractMapper.toResponse(c);
    }

    @Override
    public List<ContractResponse> getContractsByClient(Long clientId) {
        return contractDao.findByClientId(clientId).stream()
                .map(contractMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContractResponse> getContractsByFreelancer(Long freelancerId) {
        return contractDao.findByFreelancerId(freelancerId).stream()
                .map(contractMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ContractResponse updateStatus(Long id, ContractStatusUpdateRequest req) {
        Contract contract = contractDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found with id: " + id));

        Contract.ContractStatus newStatus = Contract.ContractStatus.valueOf(req.getStatus());
        // Business rules example:
        if (contract.getStatus() == Contract.ContractStatus.COMPLETED && newStatus != Contract.ContractStatus.COMPLETED) {
            throw new IllegalArgumentException("Cannot change status after completion");
        }

        contract.setStatus(newStatus);
        if (newStatus == Contract.ContractStatus.ACTIVE) {
            contract.setStartedAt(LocalDateTime.now());
        } else if (newStatus == Contract.ContractStatus.COMPLETED) {
            contract.setCompletedAt(LocalDateTime.now());
        }
        Contract updated = contractDao.save(contract);
        return contractMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void cancelContract(Long id) {
        Contract contract = contractDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found with id: " + id));
        contract.setStatus(Contract.ContractStatus.CANCELLED);
        contract.setActive(false);
        contractDao.save(contract);
    }


}
