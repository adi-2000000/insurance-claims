package com.example.insurance_claims.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.ClaimWorkflow;

public interface ClaimWorkflowRepository extends JpaRepository<ClaimWorkflow, Long> {

    Optional<ClaimWorkflow> findByClaimNumberAndStage(String claimNumber, String stage);

}