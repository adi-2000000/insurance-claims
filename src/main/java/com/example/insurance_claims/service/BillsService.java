package com.example.insurance_claims.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.example.insurance_claims.entity.Bills;

public interface BillsService {

    Bills uploadBill(Long intimationId,
                     String billNumber,
                     String billType,
                     String billDate,
                     Double billAmount,
                     String hospitalName,
                     MultipartFile file) throws IOException;

}