package com.example.insurance_claims.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.entity.Beneficiary;
import com.example.insurance_claims.service.BeneficiaryService;

@RestController
@RequestMapping("/api/beneficiary")
public class BeneficiaryController {

    @Autowired
    private BeneficiaryService service;

    @PostMapping
    public Beneficiary save(@RequestBody Beneficiary beneficiary){

        return service.saveBeneficiary(beneficiary);

    }

}