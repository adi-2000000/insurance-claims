package com.example.insurance_claims.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.insurance_claims.entity.Bills;
import com.example.insurance_claims.service.BillsService;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin("*")
public class BillsController {

    @Autowired
    private BillsService billsService;

    @PostMapping("/upload")
    public Bills uploadBill(

            @RequestParam Long intimationId,

            @RequestParam String billNumber,

            @RequestParam String billType,

            @RequestParam String billDate,

            @RequestParam Double billAmount,

            @RequestParam String hospitalName,

            @RequestParam MultipartFile file

    ) throws IOException {

        return billsService.uploadBill(
                intimationId,
                billNumber,
                billType,
                billDate,
                billAmount,
                hospitalName,
                file);

    }

}