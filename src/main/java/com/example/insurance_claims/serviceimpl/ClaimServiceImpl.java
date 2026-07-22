package com.example.insurance_claims.serviceimpl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.Claim;
import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.repository.ClaimRepository;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.service.ClaimService;

@Service
public class ClaimServiceImpl implements ClaimService {

    @Autowired
    private ClaimRepository claimRepository;

    @Autowired
    private IntimationRepository intimationRepository;

    @Override
    public Claim registerClaim(String intimationNumber) {

        Intimation intimation = intimationRepository
                .findByIntimationNumber(intimationNumber)
                .orElseThrow(() -> new RuntimeException("Intimation Not Found"));

        Claim claim = new Claim();

        claim.setIntimationNumber(intimation.getIntimationNumber());
        claim.setPatientName(intimation.getPatientName());
        claim.setPolicyNumber(intimation.getPolicyNumber());

        claim.setClaimNumber(
                "CLM-" + UUID.randomUUID().toString().substring(0,8));

        claim.setStatus("REGISTERED");

        return claimRepository.save(claim);
    }

}