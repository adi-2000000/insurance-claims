package com.example.insurance_claims.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.insurance_claims.entity.Claim;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

	boolean existsByIntimationNumber(String intimationNumber);
	
	
	

 

    // Total Claims
    long count();

    // Open Claims
    long countByStatus(String status);
	

}
