package com.SkillsSphere.Payment_Service.dao;

import com.SkillsSphere.Payment_Service.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentDao extends JpaRepository<Payment,Long> {
    List<Payment> findByContractId(Long contractId);

}
