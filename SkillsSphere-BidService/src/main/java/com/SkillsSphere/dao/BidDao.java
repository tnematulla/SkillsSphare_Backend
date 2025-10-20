package com.SkillsSphere.dao;

import com.SkillsSphere.model.Bid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface BidDao extends JpaRepository<Bid, Long>,JpaSpecificationExecutor<Bid> {
}
