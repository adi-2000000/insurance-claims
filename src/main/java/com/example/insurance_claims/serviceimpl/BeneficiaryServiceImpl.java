package com.example.insurance_claims.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.Beneficiary;
import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.repository.BeneficiaryRepository;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.service.BeneficiaryService;


@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

    @Autowired
    private BeneficiaryRepository beneficiaryRepository;

    @Autowired
    private IntimationRepository intimationRepository;

    @Override
    public Beneficiary saveBeneficiary(Beneficiary beneficiary) {

        Intimation intimation = intimationRepository
                .findById(beneficiary.getIntimationId())
                .orElseThrow(() -> new RuntimeException("Intimation Not Found"));

        return beneficiaryRepository.save(beneficiary);
    }

}