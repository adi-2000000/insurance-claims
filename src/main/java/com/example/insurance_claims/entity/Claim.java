package com.example.insurance_claims.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "claim")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long intimationId;

    private String claimNumber;

    private String intimationNumber;

    private String patientName;

    private String policyNumber;

    private String hospitalName;

    private String status;

    private LocalDateTime createdDate;

    public Claim() {
    }

    // ===========================
    // ID
    // ===========================
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // ===========================
    // Intimation Id
    // ===========================
    public Long getIntimationId() {
        return intimationId;
    }

    public void setIntimationId(Long intimationId) {
        this.intimationId = intimationId;
    }

    // ===========================
    // Claim Number
    // ===========================
    public String getClaimNumber() {
        return claimNumber;
    }

    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }

    // ===========================
    // Intimation Number
    // ===========================
    public String getIntimationNumber() {
        return intimationNumber;
    }

    public void setIntimationNumber(String intimationNumber) {
        this.intimationNumber = intimationNumber;
    }

    // ===========================
    // Patient Name
    // ===========================
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    // ===========================
    // Policy Number
    // ===========================
    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    // ===========================
    // Hospital Name
    // ===========================
    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    // ===========================
    // Status
    // ===========================
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // ===========================
    // Created Date
    // ===========================
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

}