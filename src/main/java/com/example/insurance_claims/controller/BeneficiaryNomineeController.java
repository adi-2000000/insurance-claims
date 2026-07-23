package com.example.insurance_claims.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.entity.BeneficiaryNominee;
import com.example.insurance_claims.service.BeneficiaryNomineeService;

@RestController
@RequestMapping("/api/nominee")
@CrossOrigin("*")
public class BeneficiaryNomineeController {

    @Autowired
    private BeneficiaryNomineeService nomineeService;

    @PostMapping
    public BeneficiaryNominee saveNominee(@RequestBody BeneficiaryNominee nominee) {

        return nomineeService.saveNominee(nominee);

    }

    @GetMapping("/{intimationId}")
    public List<BeneficiaryNominee> getNominee(@PathVariable Long intimationId) {

        return nomineeService.getByIntimationId(intimationId);

    }

}