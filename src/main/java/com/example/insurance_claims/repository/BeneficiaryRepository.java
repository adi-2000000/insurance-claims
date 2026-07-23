package com.example.insurance_claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.Beneficiary;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long>{

    List<Beneficiary> findByIntimationId(Long intimationId);

}