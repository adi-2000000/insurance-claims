package com.example.insurance_claims.service;

public interface ClaimWorkflowService {

    void completeFWA(String claimNumber);

    void completeTriage(String claimNumber);

    void completeAutoAdjudication(String claimNumber);

    void completePrimaryAdjudication(String claimNumber);

    void completeSecondaryAdjudication(String claimNumber);

    void completePayout(String claimNumber);

}