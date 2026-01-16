package com.example.hotelmanagement.service;


import com.example.hotelmanagement.entity.StaffEntity;
import com.example.hotelmanagement.pojo.Staffpojo;

import java.util.List;

public interface StaffInterface {
    StaffEntity getStaffById(Long staffId);
    List<StaffEntity> getAllStaff();
    String createStaff (Staffpojo staff);
    String updateStaff (Staffpojo staff);
    String deleteStaff (Long staffId);
}
