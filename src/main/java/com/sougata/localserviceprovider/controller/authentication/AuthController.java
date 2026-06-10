package com.sougata.localserviceprovider.controller.authentication;

import com.sougata.localserviceprovider.request.SignInRequest;
import com.sougata.localserviceprovider.request.SignUpRequest;
import com.sougata.localserviceprovider.response.SignInResponse;
import com.sougata.localserviceprovider.service.Authentication.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
//@CrossOrigin
@CrossOrigin(origins = "https://local-service-provider-frontend.vercel.app")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/signup")
    public String signUp(@RequestBody SignUpRequest signUpRequest)
    {
        return authService.signUp(signUpRequest);
    }

    @PostMapping("/signin")
    public SignInResponse signIn(@RequestBody SignInRequest signInRequest)
    {
        return authService.signIn(signInRequest);
    }
}
