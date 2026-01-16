package com.example.hotelmanagement.pojo;

import com.example.hotelmanagement.HotelmanagementApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Roompojo {

    public static Logger log = LoggerFactory.getLogger(HotelmanagementApplication.class);

    private String roomId;
    private String roomNumber;
    private String roomType;        // Single / Double / Suite
    private String bedType;         // King / Queen
    private Boolean acAvailable;
    private Boolean smokingAllowed;
    private Double pricePerNight;
    private String roomStatus;      // AVAILABLE / OCCUPIED / MAINTENANCE

    public Roompojo(){

    }
    public Roompojo(Boolean smokingAllowed, String roomId, String roomNumber, String roomType, String bedType, Boolean acAvailable, Double pricePerNight, String roomStatus) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.bedType = bedType;
        this.acAvailable = acAvailable;
        this.smokingAllowed = smokingAllowed;
        this.pricePerNight = pricePerNight;
        this.roomStatus = roomStatus;

        log.info("Room is "+roomId);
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
