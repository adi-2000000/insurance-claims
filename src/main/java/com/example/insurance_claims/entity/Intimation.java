package com.example.insurance_claims.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "intimation")
@Getter
@Setter
public class Intimation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String intimationNumber;

    private String patientName;

    private Integer age;

    private String gender;

    private String mobileNumber;

    private String email;

    private String hospitalName;

    private String policyNumber;

    private String disease;

    private String admissionDate;

    private String status;

    private Boolean completed;

    private LocalDateTime createdDate;

    public Intimation() {

    }

    public Intimation(Long id, String intimationNumber, String patientName, Integer age,
                      String gender, String mobileNumber, String email,
                      String hospitalName, String policyNumber, String disease,
                      String admissionDate, String status,
                      Boolean completed, LocalDateTime createdDate) {

        this.id = id;
        this.intimationNumber = intimationNumber;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.hospitalName = hospitalName;
        this.policyNumber = policyNumber;
        this.disease = disease;
        this.admissionDate = admissionDate;
        this.status = status;
        this.completed = completed;
        this.createdDate = createdDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIntimationNumber() {
        return intimationNumber;
    }

    public void setIntimationNumber(String intimationNumber) {
        this.intimationNumber = intimationNumber;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Intimation [id=" + id +
                ", intimationNumber=" + intimationNumber +
                ", patientName=" + patientName +
                ", age=" + age +
                ", gender=" + gender +
                ", mobileNumber=" + mobileNumber +
                ", email=" + email +
                ", hospitalName=" + hospitalName +
                ", policyNumber=" + policyNumber +
                ", disease=" + disease +
                ", admissionDate=" + admissionDate +
                ", status=" + status +
                ", completed=" + completed +
                ", createdDate=" + createdDate +
                "]";
    }
}