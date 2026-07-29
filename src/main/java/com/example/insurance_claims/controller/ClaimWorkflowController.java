package com.example.insurance_claims.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.service.ClaimWorkflowService;

@RestController
@RequestMapping("/workflow")
public class ClaimWorkflowController {

    @Autowired
    private ClaimWorkflowService service;

    @PostMapping("/fwa/{claimNumber}")
    public String completeFWA(@PathVariable String claimNumber) {
        service.completeFWA(claimNumber);
        return "Claim FWA Completed Successfully";
    }

    @PostMapping("/triage/{claimNumber}")
    public String completeTriage(@PathVariable String claimNumber) {
        service.completeTriage(claimNumber);
        return "Claim Triage Completed Successfully";
    }

    @PostMapping("/auto/{claimNumber}")
    public String completeAuto(@PathVariable String claimNumber) {
        service.completeAutoAdjudication(claimNumber);
        return "Auto Adjudication Completed Successfully";
    }

    @PostMapping("/primary/{claimNumber}")
    public String completePrimary(@PathVariable String claimNumber) {
        service.completePrimaryAdjudication(claimNumber);
        return "Primary Adjudication Completed Successfully";
    }

    @PostMapping("/secondary/{claimNumber}")
    public String completeSecondary(@PathVariable String claimNumber) {
        service.completeSecondaryAdjudication(claimNumber);
        return "Secondary Adjudication Completed Successfully";
    }

    @PostMapping("/payout/{claimNumber}")
    public String completePayout(@PathVariable String claimNumber) {
        service.completePayout(claimNumber);
        return "Claim Payout Completed Successfully";
    }

}