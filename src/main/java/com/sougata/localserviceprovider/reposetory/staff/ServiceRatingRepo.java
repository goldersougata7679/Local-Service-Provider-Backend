package com.sougata.localserviceprovider.reposetory.staff;

import com.sougata.localserviceprovider.model.staff.ServiceRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRatingRepo extends JpaRepository<ServiceRating,Integer> {

    ServiceRating findByBookingId(Integer bookingId);


    List<ServiceRating> findByStaffId(int staffId);
}
