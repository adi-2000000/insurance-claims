package com.example.insurance_claims.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "beneficiary_nominee")
@Getter
@Setter
public class BeneficiaryNominee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long intimationId;

    private String policyNumber;

    private String name;

    private String legalId;

    private LocalDate dateOfBirth;

    private String gender;

    private Boolean payee;

    private String relationToInsured;

    private String contactNo;

    private String email;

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

	public Boolean getPayee() {
		return payee;
	}

	public void setPayee(Boolean payee) {
		this.payee = payee;
	}

	public String getRelationToInsured() {
		return relationToInsured;
	}

	public void setRelationToInsured(String relationToInsured) {
		this.relationToInsured = relationToInsured;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	@Override
	public String toString() {
		return "BeneficiaryNominee [id=" + id + ", intimationId=" + intimationId + ", policyNumber=" + policyNumber
				+ ", name=" + name + ", legalId=" + legalId + ", dateOfBirth=" + dateOfBirth + ", gender=" + gender
				+ ", payee=" + payee + ", relationToInsured=" + relationToInsured + ", contactNo=" + contactNo
				+ ", email=" + email + ", createdDate=" + createdDate + "]";
	}

	public BeneficiaryNominee(Long id, Long intimationId, String policyNumber, String name, String legalId,
			LocalDate dateOfBirth, String gender, Boolean payee, String relationToInsured, String contactNo,
			String email, LocalDateTime createdDate) {
		super();
		this.id = id;
		this.intimationId = intimationId;
		this.policyNumber = policyNumber;
		this.name = name;
		this.legalId = legalId;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.payee = payee;
		this.relationToInsured = relationToInsured;
		this.contactNo = contactNo;
		this.email = email;
		this.createdDate = createdDate;
	}

	public BeneficiaryNominee() {
		
	}
    
    
}