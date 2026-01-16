package com.example.hotelmanagement.pojo;

import java.util.List;

public class Bookingpojo {

    private Long bookingId;

    private String bookingNumber;
    private String checkInDate;
    private String checkOutDate;
    private Integer numberOfGuests;
    private String bookingStatus;

    private Customerpojo customerpojo;
    private List<Roompojo> roompojos;

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingNumber() {
        return bookingNumber;
    }

    public void setBookingNumber(String bookingNumber) {
        this.bookingNumber = bookingNumber;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public Integer getNumberOfGuests() {
        return numberOfGuests;
    }

    public void setNumberOfGuests(Integer numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Customerpojo getCustomerpojo() {
        return customerpojo;
    }

    public void setCustomerpojo(Customerpojo customerpojo) {
        this.customerpojo = customerpojo;
    }

    public List<Roompojo> getRoompojos() {
        return roompojos;
    }

    public void setRoompojos(List<Roompojo> roompojos) {
        this.roompojos = roompojos;
    }
}
