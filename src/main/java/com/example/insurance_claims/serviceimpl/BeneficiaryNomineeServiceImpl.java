package com.example.insurance_claims.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.BeneficiaryNominee;
import com.example.insurance_claims.repository.BeneficiaryNomineeRepository;
import com.example.insurance_claims.service.BeneficiaryNomineeService;

@Service
public class BeneficiaryNomineeServiceImpl implements BeneficiaryNomineeService {

    @Autowired
    private BeneficiaryNomineeRepository nomineeRepository;

    @Override
    public BeneficiaryNominee saveNominee(BeneficiaryNominee nominee) {

        return nomineeRepository.save(nominee);

    }

    @Override
    public List<BeneficiaryNominee> getByIntimationId(Long intimationId) {

        return nomineeRepository.findByIntimationId(intimationId);

    }

}