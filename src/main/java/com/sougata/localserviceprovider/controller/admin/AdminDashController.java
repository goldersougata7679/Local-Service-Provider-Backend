package com.sougata.localserviceprovider.controller.admin;

import com.sougata.localserviceprovider.model.admin.AdminDash;
import com.sougata.localserviceprovider.model.authentication.StaffVerify;
import com.sougata.localserviceprovider.model.staff.StaffDash;
import com.sougata.localserviceprovider.service.admin.AdminDashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "https://local-service-provider-frontend.vercel.app")
@RequestMapping("/admin")
public class AdminDashController {
    @Autowired
    private AdminDashService adminDashService;


    @PostMapping("/adminprofile")
    public AdminDash getAdminDashById(@RequestParam int userId)
    {
        return adminDashService.getAdminDashById(userId);
    }

    @PostMapping("/getstaffbystatus")
    public List<StaffVerify> getStaffVerifyByStatus(@RequestParam String status)
    {
        return  adminDashService.getStaffVerifyByStatus(status);
    }


    @PutMapping("/updatestatus")
    public String updateStaffVerifyStatus(@RequestBody StaffVerify staffVerify)
    {
        return adminDashService.updateStaffVerifyStatus(staffVerify);
    }

    @PostMapping("/getstaffbybusinesstype")
    public List<StaffDash> getStaffDashByBusinessType(@RequestParam String businessType)
    {
        return adminDashService.getStaffDashByBusinessType(businessType);
    }

    @PostMapping("/getstaff")
    public List<StaffDash> getStaffDash()
    {
        return adminDashService.getStaffDash();
    }

    @PostMapping("/findbystaffid")
    public StaffDash getStaffDashByStaffId(@RequestParam int staffId)
    {
        return adminDashService.getStaffDashByStaffId(staffId);
    }

    @PostMapping("/findverifystatus")
    public StaffVerify findStaffVerifyStatusByStaffId(@RequestParam int staffId)
    {
        return adminDashService.findStaffVerifyStatusByStaffId(staffId);
    }
}
