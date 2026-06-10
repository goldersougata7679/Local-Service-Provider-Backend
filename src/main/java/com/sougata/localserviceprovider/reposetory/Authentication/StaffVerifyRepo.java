package com.sougata.localserviceprovider.reposetory.Authentication;

import com.sougata.localserviceprovider.model.authentication.StaffVerify;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Repository
public interface StaffVerifyRepo extends JpaRepository<StaffVerify,Integer> {
    List<StaffVerify> findByStatus(String status);

    StaffVerify findByStaffId(int staffId);
}
