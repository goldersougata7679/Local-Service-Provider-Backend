package com.sougata.localserviceprovider.model.authentication;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StaffVerify {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int verifyId;
    private int staffId;
    private int userId;
    private String status; // VERIFIED / PENDING / REJECTED
    private String message;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public StaffVerify(int staffId, int userId, String status, String message) {
        this.staffId = staffId;
        this.userId = userId;
        this.status = status;
        this.message = message;
    }
}
