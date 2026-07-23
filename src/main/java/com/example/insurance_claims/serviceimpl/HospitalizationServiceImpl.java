package com.example.insurance_claims.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.Hospitalization;
import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.repository.HospitalizationRepository;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.service.HospitalizationService;

@Service
public class HospitalizationServiceImpl implements HospitalizationService {

    @Autowired
    private HospitalizationRepository hospitalizationRepository;

    @Autowired
    private IntimationRepository intimationRepository;

    @Override
    public Hospitalization saveHospitalization(Hospitalization hospitalization) {

        Intimation intimation = intimationRepository
                .findById(hospitalization.getIntimationId())
                .orElseThrow(() -> new RuntimeException("Intimation Not Found"));

        return hospitalizationRepository.save(hospitalization);
    }

}