package com.sougata.localserviceprovider.reposetory.Admin;

import com.sougata.localserviceprovider.model.admin.AdminDash;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminDashRepo extends JpaRepository<AdminDash,Integer> {
    AdminDash findByUserId(int id);
}
