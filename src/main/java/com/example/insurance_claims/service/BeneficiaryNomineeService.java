package com.example.insurance_claims.service;

import java.util.List;

import com.example.insurance_claims.entity.BeneficiaryNominee;

public interface BeneficiaryNomineeService {

    BeneficiaryNominee saveNominee(BeneficiaryNominee nominee);

    List<BeneficiaryNominee> getByIntimationId(Long intimationId);

}