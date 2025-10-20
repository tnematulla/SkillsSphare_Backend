package com.SkillsSphere.service.impl;

import com.SkillsSphere.dao.BidDao;
import com.SkillsSphere.dto.*;
import com.SkillsSphere.exceptions.ResourceNotFoundException;
import com.SkillsSphere.mapper.BidMapper;
import com.SkillsSphere.model.Bid;
import com.SkillsSphere.model.Bid.Status;
import com.SkillsSphere.service.BidService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BidServiceImpl implements BidService {

    private final BidDao bidDao;
    private final BidMapper bidMapper;

    @Override
    public BidResponse createBid(BidRequest request) {
        Bid bid = bidMapper.toEntity(request);
        return bidMapper.toDTO(bidDao.save(bid));
    }

    @Override
    public List<BidResponse> getAllBids() {
        return bidDao.findAll().stream()
                .map(bidMapper::toDTO)
                .toList();
    }

    @Override
    public BidResponse getBidById(Long id) {
        Bid bid = bidDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bid not found with id: " + id));
        return bidMapper.toDTO(bid);
    }

    @Override
    public void deleteBid(Long id) {
        Bid bid = bidDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bid not found with id: " + id));
        bid.setActive(false); // soft delete
        bidDao.save(bid);
    }

    @Override
    public BidResponse updateStatus(Long id, BidStatusUpdateRequest req) {
        Bid bid = bidDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bid not found with id: " + id));
        try {
            bid.setStatus(Status.valueOf(req.getStatus()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status: " + req.getStatus());
        }
        return bidMapper.toDTO(bidDao.save(bid));
    }

    @Override
    public Page<BidResponse> searchBids(BidFilterRequest filter) {
        Pageable pageable = PageRequest.of(
                filter.getPage() != null ? filter.getPage() : 0,
                filter.getSize() != null ? filter.getSize() : 20,
                Sort.by(Sort.Direction.fromString(
                                filter.getSortDir() != null ? filter.getSortDir() : "DESC"),
                        filter.getSortBy() != null ? filter.getSortBy() : "createdAt")
        );

        Specification<Bid> spec = (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (filter.getProjectId() != null)
                predicates.getExpressions().add(cb.equal(root.get("projectId"), filter.getProjectId()));

            if (filter.getFreelancerId() != null)
                predicates.getExpressions().add(cb.equal(root.get("freelancerId"), filter.getFreelancerId()));

            if (filter.getStatus() != null) {
                try {
                    Status statusEnum = Status.valueOf(filter.getStatus());
                    predicates.getExpressions().add(cb.equal(root.get("status"), statusEnum));
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Invalid bid status filter: " + filter.getStatus());
                }
            }

            return predicates;
        };

        return bidDao.findAll(spec, pageable).map(bidMapper::toDTO);
    }
}
