package com.example.insurance_claims.service;

import com.example.insurance_claims.entity.Intimation;

public interface IntimationService {

    Intimation saveIntimation(Intimation intimation);

    Intimation completeIntimation(Long intimationId);

}