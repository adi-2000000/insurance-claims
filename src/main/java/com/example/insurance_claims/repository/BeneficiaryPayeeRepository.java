package com.example.insurance_claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.BeneficiaryPayee;

public interface BeneficiaryPayeeRepository extends JpaRepository<BeneficiaryPayee, Long> {

    List<BeneficiaryPayee> findByIntimationId(Long intimationId);

}