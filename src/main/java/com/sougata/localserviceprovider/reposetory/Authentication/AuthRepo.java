package com.sougata.localserviceprovider.reposetory.Authentication;


import com.sougata.localserviceprovider.model.authentication.AuthModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthRepo extends JpaRepository<AuthModel, Integer> {
    boolean existsByEmail(String email);

    AuthModel findByEmailAndPasswordAndRole(String email, String password, String role);
}
