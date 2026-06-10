package com.sougata.localserviceprovider.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequest {

    private String role;
    private String username;
    private String email;
    private String password;
}
