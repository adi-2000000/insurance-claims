package com.example.insurance_claims.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.entity.BeneficiaryClaimant;
import com.example.insurance_claims.service.BeneficiaryClaimantService;

@RestController
@RequestMapping("/api/claimant")
@CrossOrigin("*")
public class BeneficiaryClaimantController {

    @Autowired
    private BeneficiaryClaimantService claimantService;

    @PostMapping
    public BeneficiaryClaimant saveClaimant(@RequestBody BeneficiaryClaimant claimant) {

        return claimantService.saveClaimant(claimant);

    }

    @GetMapping("/{intimationId}")
    public List<BeneficiaryClaimant> getClaimant(@PathVariable Long intimationId) {

        return claimantService.getByIntimationId(intimationId);

    }

}