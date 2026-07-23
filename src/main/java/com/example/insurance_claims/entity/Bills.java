package com.example.insurance_claims.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bills")
public class Bills {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Which Intimation this bill belongs to
    private Long intimationId;

    private String billNumber;

    private String billType;

    private String billDate;

    private Double billAmount;

    private String hospitalName;

    // Uploaded file name
    private String fileName;

    // Uploaded file path
    private String filePath;

    public Bills() {
    }

    public Bills(Long id, Long intimationId, String billNumber,
                 String billType, String billDate,
                 Double billAmount, String hospitalName,
                 String fileName, String filePath) {

        this.id = id;
        this.intimationId = intimationId;
        this.billNumber = billNumber;
        this.billType = billType;
        this.billDate = billDate;
        this.billAmount = billAmount;
        this.hospitalName = hospitalName;
        this.fileName = fileName;
        this.filePath = filePath;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIntimationId() {
        return intimationId;
    }

    public void setIntimationId(Long intimationId) {
        this.intimationId = intimationId;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public String getBillType() {
        return billType;
    }

    public void setBillType(String billType) {
        this.billType = billType;
    }

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

    public Double getBillAmount() {
        return billAmount;
    }

    public void setBillAmount(Double billAmount) {
        this.billAmount = billAmount;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public String toString() {
        return "Bills{" +
                "id=" + id +
                ", intimationId=" + intimationId +
                ", billNumber='" + billNumber + '\'' +
                ", billType='" + billType + '\'' +
                ", billDate='" + billDate + '\'' +
                ", billAmount=" + billAmount +
                ", hospitalName='" + hospitalName + '\'' +
                ", fileName='" + fileName + '\'' +
                ", filePath='" + filePath + '\'' +
                '}';
    }
}