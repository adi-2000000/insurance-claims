package com.example.insurance_claims.serviceimpl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.Claim;
import com.example.insurance_claims.entity.ClaimWorkflow;
import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.repository.ClaimRepository;
import com.example.insurance_claims.repository.ClaimWorkflowRepository;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.service.ClaimService;

@Service
public class ClaimServiceImpl implements ClaimService {

    // ==============================
    // Claim Repository
    // ==============================
    @Autowired
    private ClaimRepository claimRepository;

    // ==============================
    // Intimation Repository
    // ==============================
    @Autowired
    private IntimationRepository intimationRepository;

    // ==============================
    // Workflow Repository
    // ==============================
    @Autowired
    private ClaimWorkflowRepository workflowRepository;

    // ==================================================
    // Auto Claim Registration
    // ==================================================
    @Override
    public Claim registerClaim(String intimationNumber) {

        // -----------------------------------------
        // Find Intimation using Intimation Number
        // -----------------------------------------
        Intimation intimation = intimationRepository
                .findByIntimationNumber(intimationNumber)
                .orElseThrow(() -> new RuntimeException("Intimation Not Found"));

        // -----------------------------------------
        // Check Claim Already Exists
        // -----------------------------------------
        if (claimRepository.existsByIntimationNumber(intimationNumber)) {
            throw new RuntimeException("Claim Already Registered");
        }

        // -----------------------------------------
        // Create Claim Object
        // -----------------------------------------
        Claim claim = new Claim();

        claim.setIntimationId(intimation.getId());

        claim.setIntimationNumber(intimation.getIntimationNumber());

        claim.setPatientName(intimation.getPatientName());

        claim.setPolicyNumber(intimation.getPolicyNumber());

        claim.setHospitalName(intimation.getHospitalName());

        // Generate Claim Number
        claim.setClaimNumber("CLM-" + UUID.randomUUID().toString().substring(0, 8));

        // Status
        claim.setStatus("OPEN");

        // Created Date
        claim.setCreatedDate(LocalDateTime.now());

        // Save Claim
        Claim savedClaim = claimRepository.save(claim);

        // =====================================================
        // STEP-1
        // Claim Registration
        // =====================================================

        ClaimWorkflow registration = new ClaimWorkflow();

        registration.setClaimNumber(savedClaim.getClaimNumber());

        registration.setStage("Claim Registration");

        registration.setStatus("COMPLETED");

        registration.setAssignee("SYSTEM");

        registration.setRemarks("Claim Registered Successfully");

        registration.setStartDateTime(LocalDateTime.now());

        registration.setEndDateTime(LocalDateTime.now());
        
        System.out.println("========== Registration ==========");
        System.out.println("Claim Number : " + registration.getClaimNumber());
        System.out.println("Stage        : " + registration.getStage());
        System.out.println("Status       : " + registration.getStatus());
        System.out.println("Assignee     : " + registration.getAssignee());
        System.out.println("Remarks      : " + registration.getRemarks());

        workflowRepository.save(registration);

        // =====================================================
        // STEP-2
        // Claim FWA
        // =====================================================

        ClaimWorkflow fwa = new ClaimWorkflow();

        fwa.setClaimNumber(savedClaim.getClaimNumber());

        fwa.setStage("Claim FWA");

        fwa.setStatus("PENDING");

        fwa.setAssignee("SYSTEM");

        fwa.setRemarks("Waiting For FWA");

        fwa.setStartDateTime(LocalDateTime.now());

        workflowRepository.save(fwa);

        // -----------------------------------------
        // Return Saved Claim
        // -----------------------------------------
        return savedClaim;
    }

}