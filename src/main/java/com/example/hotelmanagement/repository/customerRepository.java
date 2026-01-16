package com.example.hotelmanagement.repository;

import com.example.hotelmanagement.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface customerRepository extends JpaRepository<CustomerEntity, Long> {
}
