package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.HotelmanagementApplication;
import com.example.hotelmanagement.entity.*;
import com.example.hotelmanagement.pojo.*;
import com.example.hotelmanagement.service.BookingService;
import com.example.hotelmanagement.service.CustomerService;
import com.example.hotelmanagement.service.RoomService;
import com.example.hotelmanagement.service.StaffService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/home")
public class MainController {

    public static Logger log = LoggerFactory.getLogger(HotelmanagementApplication.class);

    private final CustomerService customerService;
    private final RoomService roomService;
    private final StaffService staffService;
    private final BookingService bookingService;

    public MainController(CustomerService customerService, RoomService roomService, StaffService staffService, BookingService bookingService) {
        this.customerService = customerService;
        this.roomService = roomService;
        this.staffService = staffService;
        this.bookingService = bookingService;
    }

    //Customer Application
    @GetMapping("/getcustomer")
    public CustomerEntity getcustomer(@RequestParam Long customerId)
    {
        return customerService.getCustomerById(customerId);
    }


    @GetMapping("/allcustomer")
    public List<CustomerEntity> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @PostMapping("/savecustomer")
    public String savecustomer(@RequestBody Customerpojo customer)
    {
        // Validate customer
        if (customer == null) {
            return "Customer request is empty";
        }

        // Validate KYC
        if (customer.getCustomerKyc()== null) {
            return "Customer KYC details are missing..!";
        }

        return customerService.createCustomer(customer);
    }

    @PutMapping("/updatecustomer")
    public String updatecustomer(@RequestBody Customerpojo customer)
    {
        return customerService.updateCustomer(customer);
    }

    @DeleteMapping("/deletecustomer")
    public String deletecustomer(@RequestParam Long customerId)
    {
        return customerService.deleteCustomer(customerId);
    }

    //Room Application
    @GetMapping("/getroom")
    public RoomEntity getroom(@RequestParam String roomId)
    {
        return roomService.getRoomById(roomId);
    }

    @GetMapping("/allroom")
    public List<RoomEntity> getAllRoom() {
        return roomService.getAllRoom();
    }

    @PostMapping("/saveroom")
    public String saveroom(@RequestBody Roompojo roompojo)
    {
        return roomService.createRoom(roompojo);
    }

    @PutMapping("/updateroom")
    public String updateroom(@RequestBody Roompojo roompojo)
    {
        return roomService.updateRoom(roompojo);
    }

    @DeleteMapping("/deleteroom")
    public String deleteroom(@RequestParam String roomId)
    {
        return roomService.deleteRoom(roomId);
    }

    //Booking Application
    @GetMapping("/getbooking")
    public BookingEntity getBooking(@RequestParam Long bookingId)
    {

        return bookingService.getBookingById(bookingId);
    }

    @GetMapping("/allbooking")
    public List<BookingEntity> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @PostMapping("/savebooking")
    public String savebookings(@RequestBody Bookingpojo bookingpojo)
    {

        // Validate room
        if (bookingpojo.getRoompojos() == null || bookingpojo.getRoompojos().isEmpty()) {
            return "Rooms data is empty";
        }

        // Validate customer
        if (bookingpojo.getCustomerpojo() == null) {
            return "Customer request is empty";
        }

        // Validate KYC
        if (bookingpojo.getCustomerpojo().getCustomerKyc()== null) {
            return "Customer KYC details are missing..!";
        }
        log.info("Start booking");
        return bookingService.createBooking(bookingpojo);
    }

    //Staff Application
    @GetMapping("/getstaff")
    public StaffEntity getstaff(@RequestParam Long staffId)
    {
        return staffService.getStaffById(staffId);
    }

    @GetMapping("/allstaff")
    public List<StaffEntity> getAllStaff() {
        return staffService.getAllStaff();
    }

    @PostMapping("/savestaff")
    public String savestaff(@RequestBody Staffpojo staffpojo)
    {
        return staffService.createStaff(staffpojo);
    }

    @PutMapping("/updatestaff")
    public String updatestaff(@RequestBody Staffpojo staffpojo)
    {
        return staffService.updateStaff(staffpojo);
    }

    @DeleteMapping("/deletestaff")
    public String deletestaff(@RequestParam Long roomId)
    {
        return staffService.deleteStaff(roomId);
    }

}
