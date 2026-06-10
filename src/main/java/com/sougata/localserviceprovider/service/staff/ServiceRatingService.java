package com.sougata.localserviceprovider.service.staff;

import com.sougata.localserviceprovider.model.staff.ServiceRating;
import com.sougata.localserviceprovider.reposetory.staff.ServiceRatingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRatingService {

    @Autowired
    ServiceRatingRepo serviceRatingRepo;

    public ServiceRating addServiceRating(ServiceRating serviceRating){
        return serviceRatingRepo.save(new ServiceRating(serviceRating.getUserId(),serviceRating.getStaffId(),
                serviceRating.getBookingId(),serviceRating.getUserName(),serviceRating.getRatingMessage(),
                serviceRating.getRatingStar()));
    }

    public ServiceRating findServiceRatingById(int bookingId){
        return serviceRatingRepo.findByBookingId(bookingId);
    }

    public float findAvaRating(int staffId){
        List<ServiceRating> allRatings=serviceRatingRepo.findByStaffId(staffId);
        int sum = 0;
        for(ServiceRating rating:allRatings){
            sum = sum+rating.getRatingStar();
        }
        return (float)sum/allRatings.size();
    }

    public boolean isRatingDone(int bookingId){
        ServiceRating serviceRating=serviceRatingRepo.findByBookingId(bookingId);
        if(serviceRating==null){
            return false;
        }
        return true;
    }
}
