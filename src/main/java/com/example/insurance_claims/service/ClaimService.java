package com.example.insurance_claims.service;

import com.example.insurance_claims.entity.Claim;

public interface ClaimService {

    Claim registerClaim(String intimationNumber);

}