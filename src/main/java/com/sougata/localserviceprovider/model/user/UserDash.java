package com.sougata.localserviceprovider.model.user;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDash {

    @Id
    private int userId;
    private String role;
    private String username;
    private String email;
    private String mobileNo;
    private String location;
}
