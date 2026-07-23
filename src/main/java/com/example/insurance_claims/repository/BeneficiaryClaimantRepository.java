package com.example.insurance_claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.BeneficiaryClaimant;

public interface BeneficiaryClaimantRepository extends JpaRepository<BeneficiaryClaimant, Long> {

    List<BeneficiaryClaimant> findByIntimationId(Long intimationId);

}