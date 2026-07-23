package com.example.insurance_claims.service;

import java.util.List;

import com.example.insurance_claims.entity.BeneficiaryClaimant;

public interface BeneficiaryClaimantService {

    BeneficiaryClaimant saveClaimant(BeneficiaryClaimant claimant);

    List<BeneficiaryClaimant> getByIntimationId(Long intimationId);

}