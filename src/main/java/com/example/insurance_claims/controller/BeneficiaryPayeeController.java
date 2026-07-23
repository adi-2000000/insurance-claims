package com.example.insurance_claims.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.entity.BeneficiaryPayee;
import com.example.insurance_claims.service.BeneficiaryPayeeService;

@RestController
@RequestMapping("/api/payee")
@CrossOrigin("*")
public class BeneficiaryPayeeController {

    @Autowired
    private BeneficiaryPayeeService payeeService;

    @PostMapping
    public BeneficiaryPayee savePayee(@RequestBody BeneficiaryPayee payee) {

        return payeeService.savePayee(payee);

    }

    @GetMapping("/{intimationId}")
    public List<BeneficiaryPayee> getPayee(@PathVariable Long intimationId) {

        return payeeService.getByIntimationId(intimationId);

    }

}