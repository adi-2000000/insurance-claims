package com.example.insurance_claims.serviceimpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.insurance_claims.entity.Bills;
import com.example.insurance_claims.entity.Intimation;
import com.example.insurance_claims.repository.BillsRepository;
import com.example.insurance_claims.repository.IntimationRepository;
import com.example.insurance_claims.service.BillsService;

@Service
public class BillsServiceImpl implements BillsService {

    @Autowired
    private BillsRepository billsRepository;

    @Autowired
    private IntimationRepository intimationRepository;

    @Override
    public Bills uploadBill(Long intimationId,
                            String billNumber,
                            String billType,
                            String billDate,
                            Double billAmount,
                            String hospitalName,
                            MultipartFile file) throws IOException {

        // Check Intimation Exists
        Intimation intimation = intimationRepository.findById(intimationId)
                .orElseThrow(() -> new RuntimeException("Intimation Not Found"));

        // Create Upload Folder
        Path uploadPath = Paths.get("uploads");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Generate Unique File Name
        String fileName = System.currentTimeMillis() + "_"
                + file.getOriginalFilename();

        // File Path
        Path filePath = uploadPath.resolve(fileName);

        // Save File
        Files.copy(file.getInputStream(),
                filePath,
                StandardCopyOption.REPLACE_EXISTING);

        // Save Data in Database
        Bills bills = new Bills();

        bills.setIntimationId(intimation.getId());

        bills.setBillNumber(billNumber);

        bills.setBillType(billType);

        bills.setBillDate(billDate);

        bills.setBillAmount(billAmount);

        bills.setHospitalName(hospitalName);

        bills.setFileName(fileName);

        bills.setFilePath(filePath.toString());

        return billsRepository.save(bills);

    }

}