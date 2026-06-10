package com.sougata.localserviceprovider.model.staff;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StaffDash {
    @Id
    private int staffId;
    private int userId;
    private String role;
    private String username;
    private String email;
    private String mobileNo;
    private String businessName;
    private String businessType; //CARPENTER / PLUMBER / ELECTRICIAN / AC_TECHNICIAN
    private String location; //NANDA / SINGUR / CHANDANAGAR

    public StaffDash(int staffId, int userId, String role, String username, String email) {
        this.staffId = staffId;
        this.userId = userId;
        this.role = role;
        this.username = username;
        this.email = email;
    }
}
