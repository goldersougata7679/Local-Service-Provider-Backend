package com.sougata.localserviceprovider.controller.user;


import com.sougata.localserviceprovider.model.staff.StaffDash;
import com.sougata.localserviceprovider.model.user.UserDash;
import com.sougata.localserviceprovider.service.user.UserDashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "https://local-service-provider-frontend.vercel.app")
@RequestMapping("/user")
public class UserDashController {
    @Autowired
    UserDashService userDashService;

    @PostMapping("/getuserdash")
    public UserDash getUserDash(@RequestParam int userId)
    {
        return userDashService.getUserDash(userId);
    }

    @PutMapping("/updateuserdash")
    public UserDash updateUserDash(@RequestBody UserDash userDash)
    {
        return userDashService.updateUserDash(userDash);
    }

    @PostMapping("/getallstaffdash")
    public List<StaffDash> getAllStaffDashes()
    {
        return userDashService.getAllStaffDashes();
    }

    @PostMapping("/getstaffdashbystaffid")
    public StaffDash getStaffDashesByStaffId(@RequestParam int staffId)
    {
        return userDashService.getStaffDashesByStaffId(staffId);
    }

    @PostMapping("/getstaffdashbybusinesstype")
    public List<StaffDash> getStaffDashByBusinessType(@RequestParam String businessType)
    {
        return userDashService.getStaffDashByBusinessType(businessType);
    }

    @PostMapping("/getstaffdashbylocation")
    public List<StaffDash> getStaffDashByLocation(@RequestParam String location)
    {
        return userDashService.getStaffDashByLocation(location);
    }


}
