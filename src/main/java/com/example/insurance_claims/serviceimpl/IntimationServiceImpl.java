package com.example.insurance_claims.serviceimpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.repository.BeneficiaryClaimantRepository;
import com.example.insurance_claims.repository.BeneficiaryNomineeRepository;
import com.example.insurance_claims.repository.BeneficiaryPayeeRepository;
import com.example.insurance_claims.repository.BillsRepository;
import com.example.insurance_claims.repository.HospitalizationRepository;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.repository.SurgeryRepository;
import com.example.insurance_claims.service.IntimationService;

@Service
public class IntimationServiceImpl implements IntimationService {

    @Autowired
    private IntimationRepository repository;

    @Autowired
    private BeneficiaryNomineeRepository nomineeRepository;

    @Autowired
    private BeneficiaryPayeeRepository payeeRepository;

    @Autowired
    private BeneficiaryClaimantRepository claimantRepository;

    @Autowired
    private HospitalizationRepository hospitalizationRepository;

    @Autowired
    private SurgeryRepository surgeryRepository;

    @Autowired
    private BillsRepository billsRepository;

    @Override
    public Intimation saveIntimation(Intimation intimation) {

        System.out.println("Service Hit");

        // Draft Status
        intimation.setStatus("DRAFT");

        // Not Completed
        intimation.setCompleted(false);

        // Intimation Number not generated
        intimation.setIntimationNumber(null);

        // Created Date
        intimation.setCreatedDate(LocalDateTime.now());

        return repository.save(intimation);
    }

    @Override
    public Intimation completeIntimation(Long intimationId) {

        Intimation intimation = repository.findById(intimationId)
                .orElseThrow(() -> new RuntimeException("Intimation Not Found"));

        if (Boolean.TRUE.equals(intimation.getCompleted())) {
            throw new RuntimeException("Intimation Already Completed");
        }

        if (nomineeRepository.findByIntimationId(intimationId).isEmpty()) {
            throw new RuntimeException("Nominee details are required.");
        }

        if (payeeRepository.findByIntimationId(intimationId).isEmpty()) {
            throw new RuntimeException("Payee details are required.");
        }

        if (claimantRepository.findByIntimationId(intimationId).isEmpty()) {
            throw new RuntimeException("Claimant details are required.");
        }

        if (hospitalizationRepository.findByIntimationId(intimationId).isEmpty()) {
            throw new RuntimeException("Hospitalization details are required.");
        }

        if (surgeryRepository.findByIntimationId(intimationId).isEmpty()) {
            throw new RuntimeException("Surgery details are required.");
        }

        if (billsRepository.findByIntimationId(intimationId).isEmpty()) {
            throw new RuntimeException("Bills are required.");
        }

        // Complete Intimation
        intimation.setCompleted(true);
        intimation.setStatus("COMPLETED");

        // Generate Intimation Number
        String intimationNumber = "INT-" + String.format("%06d", intimation.getId());
        intimation.setIntimationNumber(intimationNumber);

        return repository.save(intimation);
    }
}