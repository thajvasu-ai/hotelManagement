package com.example.hotelmanagement.pojo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Staffpojo {
    private Long staffId;

    private String staffName;
    private String role;            // Manager / Receptionist / Housekeeping
    private String mobileNumber;
    private String shiftTiming;

    private String employmentStatus; // ACTIVE / INACTIVE
}
