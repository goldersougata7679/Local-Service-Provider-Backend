package com.sougata.localserviceprovider.model.admin;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminDash {

    @Id
    private int adminId;
    private int userId;
    private String role;
    private String username;
    private String email;
    private String mobileNo;
}
