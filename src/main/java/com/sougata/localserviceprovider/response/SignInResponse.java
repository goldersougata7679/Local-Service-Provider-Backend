package com.sougata.localserviceprovider.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignInResponse {
    private int userId;
    private String role;
    private String username;
    private String email;
}
