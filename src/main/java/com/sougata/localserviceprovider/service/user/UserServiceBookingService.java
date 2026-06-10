package com.sougata.localserviceprovider.service.user;


import com.sougata.localserviceprovider.model.staff.StaffSlots;
import com.sougata.localserviceprovider.model.user.UserServiceBooking;
import com.sougata.localserviceprovider.reposetory.staff.StaffSlotsRepo;
import com.sougata.localserviceprovider.reposetory.user.UserServiceBookingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceBookingService {

    @Autowired
    UserServiceBookingRepo userServiceBookingRepo;


    @Autowired
    StaffSlotsRepo staffSlotsRepo;

    public UserServiceBooking createBooking(UserServiceBooking booking)
    {

        if(booking==null)
        {
            return null;
        }
        return userServiceBookingRepo.save(new UserServiceBooking(booking.getUserId(), booking.getStaffId(), booking.getBusinessType(), booking.getDate(), booking.getTime(), booking.getDescription(), booking.getLandmark(), booking.getVillage(), booking.getState(), booking.getStatus(), booking.getBusinessName()));
    }

    public List<UserServiceBooking> getBookingByUserId(int userId)
    {
        return userServiceBookingRepo.findByUserId(userId);
    }

    public  UserServiceBooking cancelBooking(UserServiceBooking userServiceBooking)
    {
        return userServiceBookingRepo.save(userServiceBooking);
    }


    //staff slots
    public StaffSlots getStaffSlots(int staffId,String bookingDate)
    {
        StaffSlots slots = staffSlotsRepo.findByStaffIdAndBookingDate(staffId,bookingDate);
        if(slots==null)
        {
            slots = staffSlotsRepo.save(new StaffSlots(staffId,bookingDate,false,false,false,false,false));
        }
        return slots;
    }

    public StaffSlots updateStaffSlots(StaffSlots slots)
    {
        return staffSlotsRepo.save(slots);
    }

    public List<UserServiceBooking> getBookingByUserIdAndStatus(int userId, String status) {

        return userServiceBookingRepo.findByUserIdAndStatus(userId,status);
    }
}
