package com.sougata.localserviceprovider.reposetory.user;


import com.sougata.localserviceprovider.model.user.UserServiceBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserServiceBookingRepo extends JpaRepository<UserServiceBooking,Integer> {

    List<UserServiceBooking> findByUserId(int userId);

    List<UserServiceBooking> findByStaffId(int staffId);

    List<UserServiceBooking> findByUserIdAndStatus(int userId, String status);
}
