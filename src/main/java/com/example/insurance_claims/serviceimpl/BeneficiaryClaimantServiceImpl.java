package com.example.insurance_claims.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.BeneficiaryClaimant;
import com.example.insurance_claims.repository.BeneficiaryClaimantRepository;
import com.example.insurance_claims.service.BeneficiaryClaimantService;

@Service
public class BeneficiaryClaimantServiceImpl implements BeneficiaryClaimantService {

    @Autowired
    private BeneficiaryClaimantRepository repository;

    @Override
    public BeneficiaryClaimant saveClaimant(BeneficiaryClaimant claimant) {

        return repository.save(claimant);

    }

    @Override
    public List<BeneficiaryClaimant> getByIntimationId(Long intimationId) {

        return repository.findByIntimationId(intimationId);

    }

}