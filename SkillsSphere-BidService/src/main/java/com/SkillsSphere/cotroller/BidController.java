package com.SkillsSphere.cotroller;

import com.SkillsSphere.dto.BidFilterRequest;
import com.SkillsSphere.dto.BidRequest;
import com.SkillsSphere.dto.BidResponse;
import com.SkillsSphere.dto.BidStatusUpdateRequest;
import com.SkillsSphere.service.BidService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping("api/v1/bids")
@RequiredArgsConstructor
@Slf4j
public class BidController {
    private final BidService bidService;

    /**
     * Freelancer creates a new bid.
     */
    @PostMapping
    public ResponseEntity<BidResponse> createBid(@Valid @RequestBody BidRequest request) {
        log.debug("Creating bid for projectId={} freelancerId={}", request.getProjectId(), request.getFreelancerId());
        BidResponse created = bidService.createBid(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Get all bids (for admin or debugging).
     */
    @GetMapping
    public ResponseEntity<List<BidResponse>> getAll() {
        return ResponseEntity.ok(bidService.getAllBids());
    }

    /**
     * Get single bid by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<BidResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bidService.getBidById(id));
    }

    /**
     * Delete bid by ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bidService.deleteBid(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    /**
     * Update bid status (e.g., ACCEPTED, REJECTED, WITHDRAWN).
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<BidResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody BidStatusUpdateRequest request) {
        log.debug("Updating bid status for bidId={} to {}", id, request.getStatus());
        BidResponse updated = bidService.updateStatus(id, request);
        return ResponseEntity.ok(updated);
    }

    /**
     * Search/filter bids with pagination and sorting.
     */
    @PostMapping("/search")
    public ResponseEntity<Page<BidResponse>> search(@Valid @RequestBody BidFilterRequest filter) {
        Page<BidResponse> page = bidService.searchBids(filter);
        return ResponseEntity.ok(page);
    }
}
