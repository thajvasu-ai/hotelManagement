package com.example.hotelmanagement.pojo;


public class CustomerKyc {

    // KYC Details
    private int kycId;
    private String idProofType;       // Aadhaar / Passport
    private String idProofNumber;
    private String idProofIssuedCountry;
    private String idProofExpiryDate;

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
