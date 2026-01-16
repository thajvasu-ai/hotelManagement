package com.example.hotelmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="staff_master")
public class StaffEntity {
    @Id
  //  @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="staff_id",nullable = false)
    private Long staffId;
    @Column(name="staff_name",nullable = false)
    private String staffName;
    @Column(name="role",nullable = false)
    private String role;            // Manager / Receptionist
    @Column(name="mobile_number",nullable = false)
    private String mobileNumber;
    @Column(name="shift_timing",nullable = false)
    private String shiftTiming;
    @Column(name="employment_status",nullable = false)
    private String employmentStatus;
}
