package com.sougata.localserviceprovider.service.Authentication;



import com.sougata.localserviceprovider.model.admin.AdminDash;
import com.sougata.localserviceprovider.model.authentication.AuthModel;
import com.sougata.localserviceprovider.model.authentication.StaffVerify;
import com.sougata.localserviceprovider.model.staff.StaffDash;
import com.sougata.localserviceprovider.model.user.UserDash;
import com.sougata.localserviceprovider.reposetory.Admin.AdminDashRepo;
import com.sougata.localserviceprovider.reposetory.Authentication.AuthRepo;
import com.sougata.localserviceprovider.reposetory.Authentication.StaffVerifyRepo;
import com.sougata.localserviceprovider.reposetory.staff.StaffDashRepo;
import com.sougata.localserviceprovider.reposetory.user.UserDashRepo;
import com.sougata.localserviceprovider.request.SignInRequest;
import com.sougata.localserviceprovider.request.SignUpRequest;
import com.sougata.localserviceprovider.response.SignInResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
//    @Autowired
//    private AuthModel authModel;
    @Autowired
    private AuthRepo authRepo;

    @Autowired
    private StaffVerifyRepo staffVerifyRepo;

    @Autowired
    private AdminDashRepo adminDashRepo;

    @Autowired
    private StaffDashRepo staffDashRepo;

    @Autowired
    private UserDashRepo userDashRepo;


    public String signUp(SignUpRequest signUpRequest) {
        if(authRepo.existsByEmail(signUpRequest.getEmail()))
        {
            return "User_Already_Exists";
        }

        AuthModel model = authRepo.save(new AuthModel(signUpRequest.getRole(),signUpRequest.getUsername()
                ,signUpRequest.getEmail(),signUpRequest.getPassword()));

        if(model.getRole().equals("STAFF"))
        {
            staffVerifyRepo.save(new StaffVerify(model.getUserId(), model.getUserId(),
                    "PENDING" ,"WAIT FOR ADMIN VERIFICATION"));

            staffDashRepo.save(new StaffDash(model.getUserId(), model.getUserId(), model.getRole(),
                    model.getUsername(), model.getEmail()));
        }
        else if(model.getRole().equals("USER"))
        {
            userDashRepo.save(new UserDash(model.getUserId(), model.getRole(), model.getUsername(),
                    model.getEmail(), "0","NULL"));
        }
        else if(model.getRole().equals("ADMIN"))
        {
            adminDashRepo.save(new AdminDash(model.getUserId(),model.getUserId(),model.getRole(),
                    model.getUsername(),model.getEmail(),"0"));
        }

        return "success";
    }

    public SignInResponse  signIn(SignInRequest signInRequest) {

        AuthModel model = authRepo.findByEmailAndPasswordAndRole(signInRequest.getEmail(),
                signInRequest.getPassword(),signInRequest.getRole());
        if(model==null)
        {
            return new SignInResponse();
        }
        return new SignInResponse(model.getUserId(),model.getRole(),model.getUsername(),model.getEmail());
    }
}
