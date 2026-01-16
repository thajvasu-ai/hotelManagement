package com.example.hotelmanagement.service;

import com.example.hotelmanagement.entity.StaffEntity;
import com.example.hotelmanagement.pojo.Staffpojo;
import com.example.hotelmanagement.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService implements  StaffInterface {

    @Autowired
    private StaffRepository staffRepository;

    public StaffEntity getStaffById(Long staffId){
        return staffRepository.findById(staffId).orElseThrow(() -> new RuntimeException("Staff not found"));
    }

    public List<StaffEntity> getAllStaff(){
        return staffRepository.findAll();
    }

    public String createStaff (Staffpojo staff){

        StaffEntity staffEntity = new StaffEntity(staff.getStaffId(),staff.getStaffName(),staff.getRole(),staff.getMobileNumber(),staff.getShiftTiming(),staff.getEmploymentStatus());
        staffRepository.save(staffEntity);

        return "Staff record saved";
    }

    public String updateStaff (Staffpojo staff) {

        Optional<StaffEntity> opt =
                staffRepository.findById(staff.getStaffId());

        if (opt.isEmpty()) {
            return "Staff record not found";
        }
        StaffEntity staffEntity = new StaffEntity(staff.getStaffId(),staff.getStaffName(),staff.getRole(),staff.getMobileNumber(),staff.getShiftTiming(),staff.getEmploymentStatus());
        staffRepository.save(staffEntity);

        return "Staff record updated";

    }

    public String deleteStaff (Long staffId){

        if (!staffRepository.existsById(staffId)) {
            return "Staff not found";
        }
        staffRepository.deleteById(staffId);
             return "Staff record deleted";

        }
}
