package com.example.insurance_claims.serviceimpl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.service.IntimationService;

@Service
public class IntimationServiceImpl implements IntimationService {

    @Autowired
    private IntimationRepository repository;

    @Override
    public Intimation saveIntimation(Intimation intimation) {

        System.out.println("Service Hit");

        // Generate Intimation Number
        intimation.setIntimationNumber(
                "INT-" + UUID.randomUUID().toString().substring(0,8));

        // Default Status
        intimation.setStatus("OPEN");

        return repository.save(intimation);
    }

}