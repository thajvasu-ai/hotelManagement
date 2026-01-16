package com.example.hotelmanagement.service;

import com.example.hotelmanagement.entity.CustomerEntity;
import com.example.hotelmanagement.pojo.Customerpojo;

import java.util.List;

public interface CustomerHotelInterface {
    CustomerEntity getCustomerById(Long customerId);
    List<CustomerEntity> getAllCustomers();
    String createCustomer (Customerpojo customer);
    String updateCustomer (Customerpojo customer);
    String deleteCustomer (Long customerId);
}
