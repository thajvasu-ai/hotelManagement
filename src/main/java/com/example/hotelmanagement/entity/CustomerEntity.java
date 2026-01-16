package com.example.hotelmanagement.entity;

import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name="customer_master")
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cust_id",nullable = false)
    private Long customerId;

    // Basic Info
    @Column(name="first_name",nullable = false)
    private String firstName;
    @Column(name="last_name",nullable = false)
    private String lastName;
    @Column(name="gender",nullable = false)
    private String gender;
    @Column(name="nationality",nullable = false)
    private String nationality;
    @Column(name="date_of_birth",nullable = false)
    private String dateOfBirth;

    // Contact Info
    @Column(name="mobile_number",nullable = false)
    private String mobileNumber;
    @Column(name="alter_mobile_number",nullable = false)
    private String alternateMobileNumber;
    @Column(name="email",nullable = false)
    private String email;
    @Column(name="address_line1",nullable = false)
    private String addressLine1;
    @Column(name="address_line2",nullable = false)
    private String addressLine2;
    @Column(name="city",nullable = false)
    private String city;
    @Column(name="state",nullable = false)
    private String state;
    @Column(name="country",nullable = false)
    private String country;
    @Column(name="postal_code",nullable = false)
    private String postalCode;



    // Preferences
    @Column(name="room_preference",nullable = false)
    private String roomPreference;
    @Column(name="food_preference",nullable = false)
    private String foodPreference;
    @Column(name="vip_status",nullable = false)
    private Boolean vipStatus;

    // Audit
    @Column(name="status",nullable = false)
    private String status;


    @OneToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    @JoinColumn(name="kyc_id")
    private CustomerKycEntity customerKycEntity;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cusEntity")
    private List<BookingEntity> bookings;



    public CustomerEntity() {
        // required by JPA
    }

    public CustomerEntity(Long customerId, String firstName, String lastName, String gender, String nationality, String dateOfBirth, String mobileNumber,
                            String alternateMobileNumber, String email, String addressLine1, String addressLine2, String city, String state, String country,
                          String postalCode, String roomPreference, String foodPreference, Boolean vipStatus, String status, CustomerKycEntity customerKycEntity) {
        this.customerId=customerId;
        this.firstName=firstName;
        this.lastName=lastName;
        this.gender=gender;
        this.nationality=nationality;
        this.dateOfBirth=dateOfBirth;
        this.mobileNumber=mobileNumber;
        this.alternateMobileNumber=alternateMobileNumber;
        this.email=email;
        this.addressLine1=addressLine1;
        this.addressLine2=addressLine2;
        this.city=city;
        this.state=state;
        this.country=country;
        this.postalCode=postalCode;
        this.roomPreference=roomPreference;
        this.foodPreference=foodPreference;
        this.vipStatus=vipStatus;
        this.status=status;
        this.customerKycEntity=customerKycEntity;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAlternateMobileNumber() {
        return alternateMobileNumber;
    }

    public void setAlternateMobileNumber(String alternateMobileNumber) {
        this.alternateMobileNumber = alternateMobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getRoomPreference() {
        return roomPreference;
    }

    public void setRoomPreference(String roomPreference) {
        this.roomPreference = roomPreference;
    }

    public String getFoodPreference() {
        return foodPreference;
    }

    public void setFoodPreference(String foodPreference) {
        this.foodPreference = foodPreference;
    }

    public Boolean getVipStatus() {
        return vipStatus;
    }

    public void setVipStatus(Boolean vipStatus) {
        this.vipStatus = vipStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public CustomerKycEntity getCustomerKycEntity() {
        return customerKycEntity;
    }

    public void setCustomerKycEntity(CustomerKycEntity customerKycEntity) {
        this.customerKycEntity = customerKycEntity;
    }
}
