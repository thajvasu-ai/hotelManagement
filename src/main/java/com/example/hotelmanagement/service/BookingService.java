package com.example.hotelmanagement.service;

import com.example.hotelmanagement.HotelmanagementApplication;
import com.example.hotelmanagement.entity.BookingEntity;
import com.example.hotelmanagement.entity.CustomerEntity;
import com.example.hotelmanagement.entity.CustomerKycEntity;
import com.example.hotelmanagement.entity.RoomEntity;
import com.example.hotelmanagement.pojo.Bookingpojo;
import com.example.hotelmanagement.pojo.Roompojo;
import com.example.hotelmanagement.repository.BookingRepository;
import com.example.hotelmanagement.repository.RoomRepositry;
import com.example.hotelmanagement.repository.customerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class BookingService {
    public static Logger log = LoggerFactory.getLogger(HotelmanagementApplication.class);

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private customerRepository customerRepo;

    @Autowired
    private RoomRepositry roomRepo;

    public BookingEntity getBookingById(Long bookingId) {

        return bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Record not found"));
    }

    public List<BookingEntity> getAllBookings() {
        return bookingRepository.findAll();
    }

    public String createBooking (Bookingpojo pojo)
    {
        log.info("Start kyc entity service");
        CustomerKycEntity customerKycEntity = new CustomerKycEntity(pojo.getCustomerpojo().getCustomerKyc().getKycId(),

                pojo.getCustomerpojo().getCustomerKyc().getIdProofType(),
                pojo.getCustomerpojo().getCustomerKyc().getIdProofNumber(),
                pojo.getCustomerpojo().getCustomerKyc().getIdProofExpiryDate(),
                pojo.getCustomerpojo().getCustomerKyc().getIdProofIssuedCountry());

        log.info("Start entity service");

        CustomerEntity cusEntity;
        cusEntity = new CustomerEntity(pojo.getCustomerpojo().getCustomerId(),pojo.getCustomerpojo().getFirstName(),pojo.getCustomerpojo().getLastName(),pojo.getCustomerpojo().getGender(),
                pojo.getCustomerpojo().getNationality(),pojo.getCustomerpojo().getDateOfBirth(),pojo.getCustomerpojo().getMobileNumber(),pojo.getCustomerpojo().getAlternateMobileNumber(),
                pojo.getCustomerpojo().getEmail(),pojo.getCustomerpojo().getAddressLine1(),pojo.getCustomerpojo().getAddressLine2(),pojo.getCustomerpojo().getCity(),
                pojo.getCustomerpojo().getState(),pojo.getCustomerpojo().getCountry(),pojo.getCustomerpojo().getPostalCode(),pojo.getCustomerpojo().getRoomPreference(),
                pojo.getCustomerpojo().getFoodPreference(),pojo.getCustomerpojo().getVipStatus(),pojo.getCustomerpojo().getStatus(),customerKycEntity);


        log.info("Start room service");
        RoomEntity roomEntity;
        roomEntity = new RoomEntity();


        List<RoomEntity> rooms = new ArrayList<>();

        for (Roompojo r : pojo.getRoompojos()) {
            log.info("r.getRoomId() = "+r.getRoomId());

            RoomEntity room = roomRepo.findById(r.getRoomId())
                    .orElseThrow(() -> new RuntimeException("Room not found: " + r.getRoomId()));
            log.info("room = "+room);
            rooms.add(room);
        }


        log.info("Start booking service");

        log.info("Rooms details "+pojo.getRoompojos().stream().count() );

        BookingEntity booking = new BookingEntity();
        booking.setBookingNumber(pojo.getBookingNumber());
        booking.setCheckInDate(pojo.getCheckInDate());
        booking.setCheckOutDate(pojo.getCheckOutDate());
        booking.setNumberOfGuests(pojo.getNumberOfGuests());
        booking.setBookingStatus(pojo.getBookingStatus());
        booking.setNumberOfRooms((int) pojo.getRoompojos().stream().count());
        booking.setCusEntity(cusEntity);
        booking.setRooms(rooms);

        log.info("Start booking save before");
        bookingRepository.save(booking);


        return "Record saved ";
    }


}
