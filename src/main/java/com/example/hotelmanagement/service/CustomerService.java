package com.example.hotelmanagement.service;

import com.example.hotelmanagement.entity.CustomerEntity;
import com.example.hotelmanagement.entity.CustomerKycEntity;
import com.example.hotelmanagement.pojo.CustomerKyc;
import com.example.hotelmanagement.pojo.Customerpojo;
import com.example.hotelmanagement.repository.customerRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Setter
@Getter
@AllArgsConstructor
public class CustomerService implements CustomerHotelInterface {

    @Autowired
    private customerRepository customerRepository;

    public CustomerEntity getCustomerById(Long customerId) {

          return customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<CustomerEntity> getAllCustomers() {
        return customerRepository.findAll();
    }

    public String createCustomer (Customerpojo customer)
    {
        CustomerKycEntity customerKycEntity = new CustomerKycEntity(customer.getCustomerKyc().getKycId(),
                customer.getCustomerKyc().getIdProofType(),
                customer.getCustomerKyc().getIdProofNumber(),
                customer.getCustomerKyc().getIdProofExpiryDate(),
                customer.getCustomerKyc().getIdProofIssuedCountry());

        CustomerEntity cusEntity;
        cusEntity = new CustomerEntity(customer.getCustomerId(),customer.getFirstName(),customer.getLastName(),customer.getGender(),
                customer.getNationality(),customer.getDateOfBirth(),customer.getMobileNumber(),customer.getAlternateMobileNumber(),
                customer.getEmail(),customer.getAddressLine1(),customer.getAddressLine2(),customer.getCity(),
                customer.getState(),customer.getCountry(),customer.getPostalCode(),customer.getRoomPreference(),
                customer.getFoodPreference(),customer.getVipStatus(),customer.getStatus(),customerKycEntity);


        customerRepository.save(cusEntity);
        return "Customer record saved";
    }

    public String updateCustomer (Customerpojo customer)
    {

        Optional<CustomerEntity> opt =
                customerRepository.findById(customer.getCustomerId());

        if (opt.isEmpty()) {
            return "Customer not found";
        }

        CustomerKycEntity customerKycEntity = new CustomerKycEntity(customer.getCustomerKyc().getKycId(),
                customer.getCustomerKyc().getIdProofType(),
                customer.getCustomerKyc().getIdProofNumber(),
                customer.getCustomerKyc().getIdProofExpiryDate(),
                customer.getCustomerKyc().getIdProofIssuedCountry());

        CustomerEntity cusEntity;
        cusEntity = new CustomerEntity(customer.getCustomerId(),customer.getFirstName(),customer.getLastName(),customer.getGender(),
                customer.getNationality(),customer.getDateOfBirth(),customer.getMobileNumber(),customer.getAlternateMobileNumber(),
                customer.getEmail(),customer.getAddressLine1(),customer.getAddressLine2(),customer.getCity(),
                customer.getState(),customer.getCountry(),customer.getPostalCode(),customer.getRoomPreference(),
                customer.getFoodPreference(),customer.getVipStatus(),customer.getStatus(),customerKycEntity);

        customerRepository.save(cusEntity);

        return "Customer record updated";
    }

    public String deleteCustomer (Long customerId)
    {

        if (!customerRepository.existsById(customerId)) {
            return "Customer not found";
        }
        customerRepository.deleteById(customerId);
        return "Customer record deleted";

    }

}
