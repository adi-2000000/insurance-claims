package com.example.insurance_claims.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.insurance_claims.dto.DashboardResponse;
import com.example.insurance_claims.service.DashboardService;

@RestController
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {

        return dashboardService.getDashboard();

    }

}