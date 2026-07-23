package com.example.insurance_claims.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.BeneficiaryPayee;
import com.example.insurance_claims.repository.BeneficiaryPayeeRepository;
import com.example.insurance_claims.service.BeneficiaryPayeeService;

@Service
public class BeneficiaryPayeeServiceImpl implements BeneficiaryPayeeService {

    @Autowired
    private BeneficiaryPayeeRepository repository;

    @Override
    public BeneficiaryPayee savePayee(BeneficiaryPayee payee) {
        return repository.save(payee);
    }

    @Override
    public List<BeneficiaryPayee> getByIntimationId(Long intimationId) {
        return repository.findByIntimationId(intimationId);
    }
}