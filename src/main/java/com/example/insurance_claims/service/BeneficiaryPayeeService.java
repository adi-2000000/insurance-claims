package com.example.insurance_claims.service;

import java.util.List;

import com.example.insurance_claims.entity.BeneficiaryPayee;

public interface BeneficiaryPayeeService {

    BeneficiaryPayee savePayee(BeneficiaryPayee payee);

    List<BeneficiaryPayee> getByIntimationId(Long intimationId);

}