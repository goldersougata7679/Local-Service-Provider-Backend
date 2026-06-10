package com.sougata.localserviceprovider.service.user;

import com.sougata.localserviceprovider.model.authentication.StaffVerify;
import com.sougata.localserviceprovider.model.staff.StaffDash;
import com.sougata.localserviceprovider.model.user.UserDash;
import com.sougata.localserviceprovider.model.user.UserServiceBooking;
import com.sougata.localserviceprovider.reposetory.Authentication.StaffVerifyRepo;
import com.sougata.localserviceprovider.reposetory.staff.StaffDashRepo;
import com.sougata.localserviceprovider.reposetory.user.UserDashRepo;
import com.sougata.localserviceprovider.reposetory.user.UserServiceBookingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDashService {

    @Autowired
    UserDashRepo userDashRepo;

    @Autowired
    StaffDashRepo staffDashRepo;

    @Autowired
    StaffVerifyRepo staffVerifyRepo;


    public UserDash getUserDash(int userId)
    {
        return userDashRepo.findByUserId(userId);
    }

    public UserDash updateUserDash(UserDash userDash)
    {
        return userDashRepo.save(userDash);
    }

    public List<StaffDash> getAllStaffDashes()
    {
        //return staffDashRepo.findAll();
        List<StaffVerify> verify=staffVerifyRepo.findByStatus("VERIFIED");
        List<StaffDash> staffDashes=new ArrayList<>();

        for(StaffVerify staffVerify:verify)
        {
            int staffId=staffVerify.getStaffId();
            staffDashes.add(staffDashRepo.findByStaffId(staffId));
        }
        return staffDashes;
    }

    public StaffDash getStaffDashesByStaffId(int staffId)
    {
        return staffDashRepo.findByStaffId(staffId);
    }

    public List<StaffDash> getStaffDashByBusinessType(String businessType)
    {
        List<StaffDash> staffDashes=new ArrayList<>();
        List<StaffDash> allStaffDashes=getAllStaffDashes();
        for(StaffDash staffDash:allStaffDashes)
        {
            if(staffDash.getBusinessType().equals(businessType))
            {
                staffDashes.add(staffDash);
            }
        }
        return  staffDashes;
    }

    public List<StaffDash> getStaffDashByLocation(String location)
    {
        List<StaffDash> staffDashes=new ArrayList<>();
        List<StaffDash> allStaffDashes=getAllStaffDashes();
        for(StaffDash staffDash:allStaffDashes)
        {
            if(staffDash.getLocation().equals(location))
            {
                staffDashes.add(staffDash);
            }
        }
        return  staffDashes;
    }



}
