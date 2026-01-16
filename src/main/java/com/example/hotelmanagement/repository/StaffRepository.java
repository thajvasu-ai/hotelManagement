package com.example.hotelmanagement.repository;

import com.example.hotelmanagement.entity.StaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffRepository  extends JpaRepository<StaffEntity, Long> {
}
