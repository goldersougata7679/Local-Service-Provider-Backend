package com.sougata.localserviceprovider.reposetory.staff;


import com.sougata.localserviceprovider.model.staff.StaffSlots;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffSlotsRepo extends JpaRepository<StaffSlots, Integer> {
    StaffSlots findByStaffIdAndBookingDate(int staffId, String bookingDate);
}
