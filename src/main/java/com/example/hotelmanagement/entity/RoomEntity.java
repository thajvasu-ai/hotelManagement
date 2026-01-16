package com.example.hotelmanagement.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="room_master")
public class RoomEntity {
    @Id
    @Column(name="room_id",nullable = false)
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String roomId;
    @Column(name="room_number",nullable = false)
    private String roomNumber;
    @Column(name="room_type",nullable = false)
    private String roomType;        // Single / Double / Suite
    @Column(name="bed_type",nullable = false)
    private String bedType;         // King / Queen
    @Column(name="ac_available",nullable = false)
    private Boolean acAvailable;
    @Column(name="smoking_allowed",nullable = false)
    private Boolean smokingAllowed;
    @Column(name="price_per_night",nullable = false)
    private Double pricePerNight;
    @Column(name="room_status",nullable = false)
    private String roomStatus;      // AVAILABLE / OCCUPIED / MAINTENANCE

    @ManyToMany( mappedBy="rooms")
    private List<BookingEntity> bookingEntities;

    public RoomEntity(){

    }
    public RoomEntity(String roomId, String roomNumber, String roomType, String bedType, Boolean acAvailable, Boolean smokingAllowed, Double pricePerNight, String roomStatus) {
        this.roomId=roomId;
        this.roomNumber=roomNumber;
        this.roomType=roomType;
        this.bedType=bedType;
        this.acAvailable=acAvailable;
        this.smokingAllowed=smokingAllowed;
        this.pricePerNight=pricePerNight;
        this.roomStatus=roomStatus;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public Boolean getAcAvailable() {
        return acAvailable;
    }

    public void setAcAvailable(Boolean acAvailable) {
        this.acAvailable = acAvailable;
    }

    public Boolean getSmokingAllowed() {
        return smokingAllowed;
    }

    public void setSmokingAllowed(Boolean smokingAllowed) {
        this.smokingAllowed = smokingAllowed;
    }

    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public String getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(String roomStatus) {
        this.roomStatus = roomStatus;
    }
}
