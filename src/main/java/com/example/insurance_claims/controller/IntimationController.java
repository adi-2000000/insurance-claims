package com.example.insurance_claims.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.service.IntimationService;

@RestController
@RequestMapping("/api/intimation")
@CrossOrigin("*")
public class IntimationController {

    @Autowired
    private IntimationService service;

    @PostMapping
    public Intimation save(@RequestBody Intimation intimation) {

        System.out.println("Controller Hit");

        return service.saveIntimation(intimation);
    }

    @PutMapping("/complete/{id}")
    public Intimation completeIntimation(@PathVariable Long id) {

        return service.completeIntimation(id);

    }

}