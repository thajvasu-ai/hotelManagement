package com.example.hotelmanagement.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="booking_details")
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="booking_Id",nullable = false)
    private Long bookingId;
    @Column(name="booking_Number",nullable = false)
    private String bookingNumber;
    @Column(name="check_In_Date",nullable = false)
    private String checkInDate;
    @Column(name="check_Out_Date",nullable = false)
    private String checkOutDate;
    @Column(name="number_Of_Guests",nullable = false)
    private Integer numberOfGuests;
    @Column(name="booking_Status",nullable = false)
    private String bookingStatus;   // BOOKED / CHECKED_IN / CHECKED_OUT
    @Column(name="number_Of_rooms",nullable = false)
    private Integer numberOfRooms;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "customer_id")
    private CustomerEntity cusEntity;

    @ManyToMany
    @JoinTable(
            name = "booking_room",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "room_id")
    )
    private List<RoomEntity> rooms;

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

    public Integer getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(Integer numberOfRooms){
        this.numberOfRooms = numberOfRooms;
    }


    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public CustomerEntity getCusEntity() {
        return cusEntity;
    }

    public void setCusEntity(CustomerEntity cusEntity) {
        this.cusEntity = cusEntity;
    }

    public List<RoomEntity> getRooms() {
        return rooms;
    }

    public void setRooms(List<RoomEntity> rooms) {
        this.rooms = rooms;
    }


}
