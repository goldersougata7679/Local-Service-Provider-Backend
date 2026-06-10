package com.sougata.localserviceprovider.reposetory.user;

import com.sougata.localserviceprovider.model.user.UserDash;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDashRepo extends JpaRepository<UserDash,Integer> {
    UserDash findByUserId(int userId);
}
