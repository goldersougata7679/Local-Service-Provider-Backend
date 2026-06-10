package com.sougata.localserviceprovider.controller.user;

import com.sougata.localserviceprovider.model.staff.ServiceRating;
import com.sougata.localserviceprovider.model.staff.StaffSlots;
import com.sougata.localserviceprovider.model.user.UserServiceBooking;
import com.sougata.localserviceprovider.service.staff.ServiceRatingService;
import com.sougata.localserviceprovider.service.user.UserServiceBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "https://local-service-provider-frontend.vercel.app")
@RequestMapping("/user")
public class UserServiceBookingController {

    @Autowired
    UserServiceBookingService userServiceBookingService;

    @PostMapping("/createbooking")
    public UserServiceBooking createBooking(@RequestBody UserServiceBooking userServiceBooking)
    {
        return userServiceBookingService.createBooking(userServiceBooking);
    }

    @PostMapping("/getbookingdetails")
    public List<UserServiceBooking> getBookingByUserId(@RequestParam int userId)
    {
        return userServiceBookingService.getBookingByUserId(userId);
    }

    @PutMapping("/cancelbooking")
    public  UserServiceBooking cancelBooking(@RequestBody UserServiceBooking userServiceBooking)
    {
        return userServiceBookingService.cancelBooking(userServiceBooking);
    }

    @PostMapping("/getslotsdetails")
    public StaffSlots getStaffSlots(@RequestParam int staffId,@RequestParam String bookingDate)
    {
        return  userServiceBookingService.getStaffSlots(staffId,bookingDate);
    }

    @PutMapping("/updateslots")
    public StaffSlots updateStaffSlots(@RequestBody StaffSlots slots)
    {
        return userServiceBookingService.updateStaffSlots(slots);
    }


    @PostMapping("/getbookingdetailsbystatus")
    public List<UserServiceBooking> getBookingByUserIdAndStatus(@RequestParam int userId,@RequestParam String status)
    {
        return userServiceBookingService.getBookingByUserIdAndStatus(userId,status);
    }


    //Rating Module
    @Autowired
    ServiceRatingService serviceRatingService;

    @PostMapping("/addrating")
    public ServiceRating addServiceRating(@RequestBody ServiceRating serviceRating)
    {
        return serviceRatingService.addServiceRating(serviceRating);
    }

    @PostMapping("/isratingdone")
    public boolean isRatingDone(@RequestParam int bookingId)
    {
        return serviceRatingService.isRatingDone(bookingId);
    }

    @PostMapping("/getratingbybooking")
    public ServiceRating getRatingByBookingId(@RequestParam int bookingId)
    {
        return serviceRatingService.findServiceRatingById(bookingId);
    }
}


