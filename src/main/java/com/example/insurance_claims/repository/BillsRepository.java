package com.example.insurance_claims.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.insurance_claims.entity.Bills;

@Repository
public interface BillsRepository extends JpaRepository<Bills, Long> {

    List<Bills> findByIntimationId(Long intimationId);

}