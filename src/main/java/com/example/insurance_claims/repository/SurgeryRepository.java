package com.example.insurance_claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.Surgery;

public interface SurgeryRepository extends JpaRepository<Surgery, Long>{

    List<Surgery> findByIntimationId(Long intimationId);

}