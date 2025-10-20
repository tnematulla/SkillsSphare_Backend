package com.SkillsSphere.service;

import com.SkillsSphere.dto.BidFilterRequest;
import com.SkillsSphere.dto.BidRequest;
import com.SkillsSphere.dto.BidResponse;
import com.SkillsSphere.dto.BidStatusUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BidService {
    BidResponse createBid(BidRequest request);

    List<BidResponse> getAllBids();

    BidResponse getBidById(Long id);

    void deleteBid(Long id);

    BidResponse updateStatus(Long id, @Valid BidStatusUpdateRequest request);

    Page<BidResponse> searchBids(@Valid BidFilterRequest filter);

}
