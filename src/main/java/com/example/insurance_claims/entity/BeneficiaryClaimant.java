package com.example.insurance_claims.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "beneficiary_claimant")
@Getter
@Setter
public class BeneficiaryClaimant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long intimationId;

    private String policyNumber;

    private String name;

    private String legalId;

    private LocalDate dateOfBirth;

    private String gender;

    private String relationToInsured;

    private String mobileNumber;

    private String email;

    @Column(length = 500)
    private String address;

    private String city;

    private String state;

    private String pincode;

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

	public String getRelationToInsured() {
		return relationToInsured;
	}

	public void setRelationToInsured(String relationToInsured) {
		this.relationToInsured = relationToInsured;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	@Override
	public String toString() {
		return "BeneficiaryClaimant [id=" + id + ", intimationId=" + intimationId + ", policyNumber=" + policyNumber
				+ ", name=" + name + ", legalId=" + legalId + ", dateOfBirth=" + dateOfBirth + ", gender=" + gender
				+ ", relationToInsured=" + relationToInsured + ", mobileNumber=" + mobileNumber + ", email=" + email
				+ ", address=" + address + ", city=" + city + ", state=" + state + ", pincode=" + pincode
				+ ", createdDate=" + createdDate + "]";
	}

	public BeneficiaryClaimant(Long id, Long intimationId, String policyNumber, String name, String legalId,
			LocalDate dateOfBirth, String gender, String relationToInsured, String mobileNumber, String email,
			String address, String city, String state, String pincode, LocalDateTime createdDate) {
		super();
		this.id = id;
		this.intimationId = intimationId;
		this.policyNumber = policyNumber;
		this.name = name;
		this.legalId = legalId;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.relationToInsured = relationToInsured;
		this.mobileNumber = mobileNumber;
		this.email = email;
		this.address = address;
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.createdDate = createdDate;
	}

	public BeneficiaryClaimant() {
		
	}
    
    
}