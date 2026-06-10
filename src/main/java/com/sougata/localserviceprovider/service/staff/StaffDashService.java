package com.sougata.localserviceprovider.service.staff;

import com.sougata.localserviceprovider.model.authentication.StaffVerify;
import com.sougata.localserviceprovider.model.staff.StaffDash;
import com.sougata.localserviceprovider.model.staff.StaffSlots;
import com.sougata.localserviceprovider.model.user.UserDash;
import com.sougata.localserviceprovider.model.user.UserServiceBooking;
import com.sougata.localserviceprovider.reposetory.Authentication.StaffVerifyRepo;
import com.sougata.localserviceprovider.reposetory.staff.StaffDashRepo;
import com.sougata.localserviceprovider.reposetory.staff.StaffSlotsRepo;
import com.sougata.localserviceprovider.reposetory.user.UserDashRepo;
import com.sougata.localserviceprovider.reposetory.user.UserServiceBookingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffDashService {

    @Autowired
    StaffDashRepo staffDashRepo;

    @Autowired
    StaffVerifyRepo staffVerifyRepo;

    @Autowired
    UserServiceBookingRepo userServiceBookingRepo;

    @Autowired
    UserDashRepo userDashRepo;

    @Autowired
    StaffSlotsRepo staffSlotsRepo;

    public StaffVerify findStaffVerifyStatusByStaffId(int staffId)
    {
        return staffVerifyRepo.findByStaffId(staffId);
    }

    public StaffDash findStaffDashByStaffId(int staffId)
    {
        return staffDashRepo.findByStaffId(staffId);
    }

    public String updateStaffDashProfile(StaffDash staffDash)
    {
        staffDashRepo.save(staffDash);
        return "success";
    }

    public Boolean isProfileCompleteByStaffId(int staffId)
    {
        StaffDash staffDash = staffDashRepo.findByStaffId(staffId);
        if(staffDash.getBusinessType()==null)
        {
            return false;
        }
        return true;
    }



    public List<UserServiceBooking> getBookingByStaffId(int staffId)
    {
        return userServiceBookingRepo.findByStaffId(staffId);
    }

    public UserDash getUserDashByUserId(int userId)
    {
        return userDashRepo.findByUserId(userId);
    }

    public StaffSlots updateStaffSlots(StaffSlots staffSlots)
    {
        return staffSlotsRepo.save(staffSlots);
    }

    public StaffSlots getStaffSlotsByStaffIdAndDate(int staffId,String date)
    {
        return staffSlotsRepo.findByStaffIdAndBookingDate(staffId,date);
    }
}
