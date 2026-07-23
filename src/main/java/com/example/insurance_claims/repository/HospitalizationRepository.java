package com.example.insurance_claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.Hospitalization;

public interface HospitalizationRepository extends JpaRepository<Hospitalization, Long>{

    List<Hospitalization> findByIntimationId(Long intimationId);

}