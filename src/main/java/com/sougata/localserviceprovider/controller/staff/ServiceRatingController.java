package com.sougata.localserviceprovider.controller.staff;

import com.sougata.localserviceprovider.model.staff.ServiceRating;
import com.sougata.localserviceprovider.service.staff.ServiceRatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/staff")
public class ServiceRatingController {

    @Autowired
    ServiceRatingService serviceRatingService;


    @PostMapping("/getratingbybookingid")
    public ServiceRating findServiceRatingById(@RequestParam int bookingId)
    {
        return serviceRatingService.findServiceRatingById(bookingId);
    }


    @PostMapping("/getavgratingbystaffid")
    public float findAvgRating(@RequestParam int staffId)
    {
        return serviceRatingService.findAvaRating(staffId);
    }
}
