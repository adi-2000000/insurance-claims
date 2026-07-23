package com.example.insurance_claims.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hospitalization")
public class Hospitalization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long intimationId;

    private String hospitalName;

    private String admissionDate;

    private String dischargeDate;

    private String roomType;

    private String treatingDoctor;

    private String diagnosis;

    public Hospitalization() {
    }

    public Hospitalization(Long id, Long intimationId, String hospitalName,
                           String admissionDate, String dischargeDate,
                           String roomType, String treatingDoctor,
                           String diagnosis) {

        this.id = id;
        this.intimationId = intimationId;
        this.hospitalName = hospitalName;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.roomType = roomType;
        this.treatingDoctor = treatingDoctor;
        this.diagnosis = diagnosis;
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

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(String dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getTreatingDoctor() {
        return treatingDoctor;
    }

    public void setTreatingDoctor(String treatingDoctor) {
        this.treatingDoctor = treatingDoctor;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

}