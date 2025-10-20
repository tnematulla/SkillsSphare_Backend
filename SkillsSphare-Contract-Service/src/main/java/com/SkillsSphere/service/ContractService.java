package com.SkillsSphere.service;

import com.SkillsSphere.dto.*;

import java.util.List;

public interface ContractService {
    ContractResponse createContract(ContractRequest request);
    ContractResponse getContractById(Long id);
    List<ContractResponse> getContractsByClient(Long clientId);
    List<ContractResponse> getContractsByFreelancer(Long freelancerId);
    ContractResponse updateStatus(Long id, ContractStatusUpdateRequest req);
    void cancelContract(Long id);
}
