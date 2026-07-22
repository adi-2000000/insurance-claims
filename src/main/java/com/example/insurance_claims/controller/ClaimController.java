package com.example.insurance_claims.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.dto.ClaimRequest;
import com.example.insurance_claims.entity.Claim;
import com.example.insurance_claims.service.ClaimService;

@RestController
@RequestMapping("/claim")
public class ClaimController {

    @Autowired
    private ClaimService service;

    @PostMapping("/register")
    public Claim register(@RequestBody ClaimRequest request){

        return service.registerClaim(request.getIntimationNumber());

    }

}