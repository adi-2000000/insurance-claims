package com.example.insurance_claims.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.insurance_claims.dto.DashboardResponse;
import com.example.insurance_claims.repository.ClaimRepository;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    // ==========================
    // Intimation Repository
    // ==========================
    @Autowired
    private IntimationRepository intimationRepository;

    // ==========================
    // Claim Repository
    // ==========================
    @Autowired
    private ClaimRepository claimRepository;

    @Override
    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        // ==========================
        // Total Intimation
        // ==========================
        response.setTotalIntimation(intimationRepository.count());

        // ==========================
        // Total Claim
        // ==========================
        response.setTotalClaim(claimRepository.count());

        // ==========================
        // Open Claim
        // ==========================
        response.setOpenClaim(claimRepository.countByStatus("OPEN"));

        // ==========================
        // Completed Claim
        // ==========================
        response.setCompletedClaim(claimRepository.countByStatus("COMPLETED"));

        // ==========================
        // Rejected Claim
        // ==========================
        response.setRejectedClaim(claimRepository.countByStatus("REJECTED"));

        return response;
    }

}