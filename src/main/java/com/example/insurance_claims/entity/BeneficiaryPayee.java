package com.example.insurance_claims.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "beneficiary_payee")
@Getter
@Setter
public class BeneficiaryPayee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long intimationId;

    private String policyNumber;

    private String name;

    private String legalId;

    private LocalDate dateOfBirth;

    private String gender;

    private Double splitPercentage;

    private String email;

    private String bankName;

    private String accountNumber;

    private String ifscCode;

    private LocalDateTime createdDate;

    @PrePersist
    public void prePersist() {
        createdDate = LocalDateTime.now();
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

	public String getPolicyNumber() {
		return policyNumber;
	}

	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLegalId() {
		return legalId;
	}

	public void setLegalId(String legalId) {
		this.legalId = legalId;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Double getSplitPercentage() {
		return splitPercentage;
	}

	public void setSplitPercentage(Double splitPercentage) {
		this.splitPercentage = splitPercentage;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	@Override
	public String toString() {
		return "BeneficiaryPayee [id=" + id + ", intimationId=" + intimationId + ", policyNumber=" + policyNumber
				+ ", name=" + name + ", legalId=" + legalId + ", dateOfBirth=" + dateOfBirth + ", gender=" + gender
				+ ", splitPercentage=" + splitPercentage + ", email=" + email + ", bankName=" + bankName
				+ ", accountNumber=" + accountNumber + ", ifscCode=" + ifscCode + ", createdDate=" + createdDate + "]";
	}

	public BeneficiaryPayee(Long id, Long intimationId, String policyNumber, String name, String legalId,
			LocalDate dateOfBirth, String gender, Double splitPercentage, String email, String bankName,
			String accountNumber, String ifscCode, LocalDateTime createdDate) {
		super();
		this.id = id;
		this.intimationId = intimationId;
		this.policyNumber = policyNumber;
		this.name = name;
		this.legalId = legalId;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.splitPercentage = splitPercentage;
		this.email = email;
		this.bankName = bankName;
		this.accountNumber = accountNumber;
		this.ifscCode = ifscCode;
		this.createdDate = createdDate;
	}

	public BeneficiaryPayee() {
		
	}
    
    
}