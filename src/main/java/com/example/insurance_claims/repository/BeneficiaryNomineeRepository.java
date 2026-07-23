package com.example.insurance_claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.BeneficiaryNominee;

public interface BeneficiaryNomineeRepository extends JpaRepository<BeneficiaryNominee, Long> {

    List<BeneficiaryNominee> findByIntimationId(Long intimationId);

}