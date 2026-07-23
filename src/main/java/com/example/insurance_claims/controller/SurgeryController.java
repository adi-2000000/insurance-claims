package com.example.insurance_claims.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.entity.Surgery;
import com.example.insurance_claims.service.SurgeryService;

@RestController
@RequestMapping("/api/surgery")
public class SurgeryController {

    @Autowired
    private SurgeryService service;

    @PostMapping
    public Surgery save(@RequestBody Surgery surgery){

        return service.saveSurgery(surgery);

    }

}