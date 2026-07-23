package com.example.insurance_claims.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.entity.Surgery;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.repository.SurgeryRepository;
import com.example.insurance_claims.service.SurgeryService;

@Service
public class SurgeryServiceImpl implements SurgeryService {

    @Autowired
    private SurgeryRepository surgeryRepository;

    @Autowired
    private IntimationRepository intimationRepository;

    @Override
    public Surgery saveSurgery(Surgery surgery) {

        Intimation intimation = intimationRepository
                .findById(surgery.getIntimationId())
                .orElseThrow(() -> new RuntimeException("Intimation Not Found"));

        return surgeryRepository.save(surgery);
    }

}