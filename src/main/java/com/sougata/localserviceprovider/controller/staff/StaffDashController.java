package com.sougata.localserviceprovider.controller.staff;


import com.sougata.localserviceprovider.model.authentication.StaffVerify;
import com.sougata.localserviceprovider.model.staff.StaffDash;
import com.sougata.localserviceprovider.model.staff.StaffSlots;
import com.sougata.localserviceprovider.model.user.UserDash;
import com.sougata.localserviceprovider.model.user.UserServiceBooking;
import com.sougata.localserviceprovider.service.staff.StaffDashService;
import com.sougata.localserviceprovider.service.user.UserServiceBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "https://local-service-provider-frontend.vercel.app")
@RequestMapping("/staff")
public class StaffDashController {

    @Autowired
    StaffDashService staffDashService;



    @PostMapping("/findverifystatus")
    public StaffVerify findStaffVerifyStatusByStaffId(@RequestParam int staffId)
    {
        return staffDashService.findStaffVerifyStatusByStaffId(staffId);
    }

    @PostMapping("/findstaff")
    public StaffDash findStaffDashByStaffId(@RequestParam int staffId)
    {
        return staffDashService.findStaffDashByStaffId(staffId);
    }

    @PostMapping("/isprofilecompleted")
    public Boolean isProfileCompleteByStaffId(@RequestParam int staffId)
    {
        return staffDashService.isProfileCompleteByStaffId(staffId);
    }

    @PutMapping("/updateprofile")
    public String updateStaffDashProfile(@RequestBody StaffDash staffDash)
    {
        return staffDashService.updateStaffDashProfile(staffDash);
    }


    @PostMapping("/getbookings")
    public List<UserServiceBooking> getBookingByStaffId(@RequestParam int staffId)
    {
        return staffDashService.getBookingByStaffId(staffId);
    }

    @PostMapping("/getuserbyuserid")
    public UserDash getUserDashByUserId(@RequestParam int userId)
    {
        return staffDashService.getUserDashByUserId(userId);
    }


    //slots Management
    @PostMapping("/getslotdetails")
    public StaffSlots getStaffSlotsByStaffIdAndDate(@RequestParam int staffId,@RequestParam String date)
    {
        return staffDashService.getStaffSlotsByStaffIdAndDate(staffId, date);
    }


    @PutMapping("/updateslot")
    public StaffSlots updateStaffSlots(@RequestBody StaffSlots staffSlots)
    {
        return staffDashService.updateStaffSlots(staffSlots);
    }

}
