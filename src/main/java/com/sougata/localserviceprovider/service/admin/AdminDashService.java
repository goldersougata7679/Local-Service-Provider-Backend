package com.sougata.localserviceprovider.service.admin;

import com.sougata.localserviceprovider.model.admin.AdminDash;
import com.sougata.localserviceprovider.model.authentication.StaffVerify;
import com.sougata.localserviceprovider.model.staff.StaffDash;
import com.sougata.localserviceprovider.reposetory.Admin.AdminDashRepo;
import com.sougata.localserviceprovider.reposetory.Authentication.StaffVerifyRepo;
import com.sougata.localserviceprovider.reposetory.staff.StaffDashRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminDashService {

    @Autowired
    private AdminDashRepo adminDashRepo;

    @Autowired
    private StaffVerifyRepo staffVerifyRepo;

    @Autowired
    private StaffDashRepo staffDashRepo;

    public List<StaffVerify> getStaffVerifyByStatus(String status)
    {
        return staffVerifyRepo.findByStatus(status);
    }

    public StaffVerify findStaffVerifyStatusByStaffId(int staffId)
    {
        return staffVerifyRepo.findByStaffId(staffId);
    }

        public String updateStaffVerifyStatus(StaffVerify staffVerify)
    {
        staffVerifyRepo.save(staffVerify);
        return "success";
    }

    public List<StaffDash> getStaffDashByBusinessType(String businessType)
    {
        return staffDashRepo.findByBusinessType(businessType);
    }

    public List<StaffDash> getStaffDash()
    {
        return staffDashRepo.findAll();
    }

    public StaffDash getStaffDashByStaffId(int staffId)
    {
        return staffDashRepo.findByStaffId(staffId);
    }


    public AdminDash getAdminDashById(int id)
    {
        return adminDashRepo.findByUserId(id);
    }

}
