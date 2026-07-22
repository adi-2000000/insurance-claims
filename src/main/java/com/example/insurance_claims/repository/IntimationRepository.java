package com.example.insurance_claims.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance_claims.entity.Intimation;

public interface IntimationRepository extends JpaRepository<Intimation, Long>{

    Optional<Intimation> findByIntimationNumber(String intimationNumber);

}