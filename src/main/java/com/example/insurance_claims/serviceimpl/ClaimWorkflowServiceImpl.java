package com.example.insurance_claims.serviceimpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.entity.ClaimWorkflow;
import com.example.insurance_claims.repository.ClaimWorkflowRepository;
import com.example.insurance_claims.service.ClaimWorkflowService;

@Service
public class ClaimWorkflowServiceImpl implements ClaimWorkflowService {

    @Autowired
    private ClaimWorkflowRepository repository;

    // ===========================================================
    // STEP-1
    // COMPLETE FWA
    // ===========================================================

    @Override
    public void completeFWA(String claimNumber) {

        ClaimWorkflow fwa = repository
                .findByClaimNumberAndStage(claimNumber, "Claim FWA")
                .orElseThrow(() -> new RuntimeException("FWA Stage Not Found"));

        // Complete FWA
        fwa.setStatus("COMPLETED");
        fwa.setRemarks("FWA Completed Successfully");
        fwa.setEndDateTime(LocalDateTime.now());

        repository.save(fwa);

        // Create Claim Triage
        ClaimWorkflow triage = new ClaimWorkflow();

        triage.setClaimNumber(claimNumber);
        triage.setStage("Claim Triage");
        triage.setStatus("PENDING");
        triage.setAssignee("SYSTEM");
        triage.setRemarks("Waiting For Claim Triage");
        triage.setStartDateTime(LocalDateTime.now());

        repository.save(triage);
    }

    // ===========================================================
    // STEP-2
    // COMPLETE TRIAGE
    // ===========================================================

    @Override
    public void completeTriage(String claimNumber) {

        ClaimWorkflow triage = repository
                .findByClaimNumberAndStage(claimNumber, "Claim Triage")
                .orElseThrow(() -> new RuntimeException("Claim Triage Stage Not Found"));

        triage.setStatus("COMPLETED");
        triage.setRemarks("Claim Triage Completed");
        triage.setEndDateTime(LocalDateTime.now());

        repository.save(triage);

        ClaimWorkflow auto = new ClaimWorkflow();

        auto.setClaimNumber(claimNumber);
        auto.setStage("Auto Adjudication");
        auto.setStatus("PENDING");
        auto.setAssignee("SYSTEM");
        auto.setRemarks("Waiting For Auto Adjudication");
        auto.setStartDateTime(LocalDateTime.now());

        repository.save(auto);
    }

    // ===========================================================
    // STEP-3
    // AUTO ADJUDICATION
    // ===========================================================

    @Override
    public void completeAutoAdjudication(String claimNumber) {

        ClaimWorkflow auto = repository
                .findByClaimNumberAndStage(claimNumber, "Auto Adjudication")
                .orElseThrow(() -> new RuntimeException("Auto Adjudication Stage Not Found"));

        auto.setStatus("COMPLETED");
        auto.setRemarks("Auto Adjudication Completed");
        auto.setEndDateTime(LocalDateTime.now());

        repository.save(auto);

        ClaimWorkflow primary = new ClaimWorkflow();

        primary.setClaimNumber(claimNumber);
        primary.setStage("Primary Adjudication");
        primary.setStatus("PENDING");
        primary.setAssignee("Sam");
        primary.setRemarks("Waiting For Primary Adjudication");
        primary.setStartDateTime(LocalDateTime.now());

        repository.save(primary);
    }

    // ===========================================================
    // STEP-4
    // PRIMARY ADJUDICATION
    // ===========================================================

    @Override
    public void completePrimaryAdjudication(String claimNumber) {

        ClaimWorkflow primary = repository
                .findByClaimNumberAndStage(claimNumber, "Primary Adjudication")
                .orElseThrow(() -> new RuntimeException("Primary Adjudication Stage Not Found"));

        primary.setStatus("COMPLETED");
        primary.setRemarks("Primary Adjudication Completed");
        primary.setEndDateTime(LocalDateTime.now());

        repository.save(primary);

        ClaimWorkflow secondary = new ClaimWorkflow();

        secondary.setClaimNumber(claimNumber);
        secondary.setStage("Secondary Adjudication");
        secondary.setStatus("PENDING");
        secondary.setAssignee("Nick");
        secondary.setRemarks("Waiting For Secondary Adjudication");
        secondary.setStartDateTime(LocalDateTime.now());

        repository.save(secondary);
    }

    // ===========================================================
    // STEP-5
    // SECONDARY ADJUDICATION
    // ===========================================================

    @Override
    public void completeSecondaryAdjudication(String claimNumber) {

        ClaimWorkflow secondary = repository
                .findByClaimNumberAndStage(claimNumber, "Secondary Adjudication")
                .orElseThrow(() -> new RuntimeException("Secondary Adjudication Stage Not Found"));

        secondary.setStatus("COMPLETED");
        secondary.setRemarks("Secondary Adjudication Completed");
        secondary.setEndDateTime(LocalDateTime.now());

        repository.save(secondary);

        ClaimWorkflow payout = new ClaimWorkflow();

        payout.setClaimNumber(claimNumber);
        payout.setStage("Claim Payout");
        payout.setStatus("PENDING");
        payout.setAssignee("Finance");
        payout.setRemarks("Waiting For Claim Payout");
        payout.setStartDateTime(LocalDateTime.now());

        repository.save(payout);
    }

    // ===========================================================
    // STEP-6
    // CLAIM PAYOUT
    // ===========================================================

    @Override
    public void completePayout(String claimNumber) {

        ClaimWorkflow payout = repository
                .findByClaimNumberAndStage(claimNumber, "Claim Payout")
                .orElseThrow(() -> new RuntimeException("Claim Payout Stage Not Found"));

        payout.setStatus("COMPLETED");
        payout.setRemarks("Claim Payout Completed");
        payout.setEndDateTime(LocalDateTime.now());

        repository.save(payout);

        ClaimWorkflow closed = new ClaimWorkflow();

        closed.setClaimNumber(claimNumber);
        closed.setStage("Claim Closed");
        closed.setStatus("COMPLETED");
        closed.setAssignee("SYSTEM");
        closed.setRemarks("Claim Closed Successfully");
        closed.setStartDateTime(LocalDateTime.now());
        closed.setEndDateTime(LocalDateTime.now());

        repository.save(closed);
    }

}