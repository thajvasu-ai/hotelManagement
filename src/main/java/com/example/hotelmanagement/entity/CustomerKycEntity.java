package com.example.hotelmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name="customer_kyc_master")
public class CustomerKycEntity {

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="kyc_id",nullable = false)
    private int kycId;
    // KYC Details
    @Column(name="id_proof_type",nullable = false)
    private String idProofType;
    @Column(name="id_proof_number",nullable = false)
    private String idProofNumber;
    @Column(name="id_proof_issued_country",nullable = false)
    private String idProofIssuedCountry;
    @Column(name="id_proof_expiry_date",nullable = false)
    private String idProofExpiryDate;

    public CustomerKycEntity(){

    }
    public CustomerKycEntity(int kycId, String idProofType, String idProofNumber, String idProofExpiryDate, String idProofIssuedCountry) {
        this.kycId=kycId;
        this.idProofType=idProofType;
        this.idProofNumber=idProofNumber;
        this.idProofExpiryDate=idProofExpiryDate;
        this.idProofIssuedCountry=idProofIssuedCountry;
    }

    public int getKycId() {
        return kycId;
    }

    public void setKycId(int kycId) {
        this.kycId = kycId;
    }

    public String getIdProofType() {
        return idProofType;
    }

    public void setIdProofType(String idProofType) {
        this.idProofType = idProofType;
    }

    public String getIdProofNumber() {
        return idProofNumber;
    }

    public void setIdProofNumber(String idProofNumber) {
        this.idProofNumber = idProofNumber;
    }

    public String getIdProofIssuedCountry() {
        return idProofIssuedCountry;
    }

    public void setIdProofIssuedCountry(String idProofIssuedCountry) {
        this.idProofIssuedCountry = idProofIssuedCountry;
    }

    public String getIdProofExpiryDate() {
        return idProofExpiryDate;
    }

    public void setIdProofExpiryDate(String idProofExpiryDate) {
        this.idProofExpiryDate = idProofExpiryDate;
    }
}
