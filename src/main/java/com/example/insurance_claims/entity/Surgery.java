package com.example.insurance_claims.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "surgery")
public class Surgery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long intimationId;

    private String surgeryName;

    private String surgeryDate;

    private String surgeonName;

    private String surgeryType;

    private Double estimatedCost;

    public Surgery() {
    }

    public Surgery(Long id, Long intimationId, String surgeryName,
                   String surgeryDate, String surgeonName,
                   String surgeryType, Double estimatedCost) {

        this.id = id;
        this.intimationId = intimationId;
        this.surgeryName = surgeryName;
        this.surgeryDate = surgeryDate;
        this.surgeonName = surgeonName;
        this.surgeryType = surgeryType;
        this.estimatedCost = estimatedCost;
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

    public String getSurgeryName() {
        return surgeryName;
    }

    public void setSurgeryName(String surgeryName) {
        this.surgeryName = surgeryName;
    }

    public String getSurgeryDate() {
        return surgeryDate;
    }

    public void setSurgeryDate(String surgeryDate) {
        this.surgeryDate = surgeryDate;
    }

    public String getSurgeonName() {
        return surgeonName;
    }

    public void setSurgeonName(String surgeonName) {
        this.surgeonName = surgeonName;
    }

    public String getSurgeryType() {
        return surgeryType;
    }

    public void setSurgeryType(String surgeryType) {
        this.surgeryType = surgeryType;
    }

    public Double getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(Double estimatedCost) {
        this.estimatedCost = estimatedCost;
    }
}