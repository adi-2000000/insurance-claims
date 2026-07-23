package com.example.insurance_claims.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.entity.Hospitalization;
import com.example.insurance_claims.service.HospitalizationService;

@RestController
@RequestMapping("/api/hospitalization")
public class HospitalizationController {

    @Autowired
    private HospitalizationService service;

    @PostMapping
    public Hospitalization save(@RequestBody Hospitalization hospitalization){

        return service.saveHospitalization(hospitalization);

    }

}