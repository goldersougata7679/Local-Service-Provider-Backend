package com.sougata.localserviceprovider.reposetory.staff;

import com.sougata.localserviceprovider.model.staff.StaffDash;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StaffDashRepo extends JpaRepository<StaffDash,Integer> {

    List<StaffDash> findByBusinessType(String businessType);

    StaffDash findByStaffId(int staffId);

}
