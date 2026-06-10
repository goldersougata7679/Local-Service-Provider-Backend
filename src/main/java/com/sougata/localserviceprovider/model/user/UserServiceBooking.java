package com.sougata.localserviceprovider.model.user;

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
@AllArgsConstructor
@NoArgsConstructor
public class UserServiceBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;

    private int userId;
    private int staffId;
    private String businessType;
    private String date;
    private String time;
    private String description;

    // Split Address Fields
    private String landmark;
    private String village;
    private String state;

    private String status;// e.g., PENDING, ACCEPTED, COMPLETED, REJECTED

    // Booking kab bani (Auto-set)
    @CreationTimestamp
    private LocalDateTime createdAt;

    // Booking kab last update hui (Auto-update)
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    //New added
    private String businessName;

    public UserServiceBooking(int userId, int staffId, String businessType, String date, String time,
                              String description, String landmark, String village, String state, String status , String businessName) {
        this.userId = userId;
        this.staffId = staffId;
        this.businessType = businessType;
        this.date = date;
        this.time = time;
        this.description = description;
        this.landmark = landmark;
        this.village = village;
        this.state = state;
        this.status = status;
        this.businessName = businessName;
    }
}