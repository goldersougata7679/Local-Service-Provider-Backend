package com.sougata.localserviceprovider.model.staff;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceRating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int ratingId;
    int userId;
    int staffId;
    int bookingId;
    String userName;

    String ratingMessage;
    int ratingStar; // 1 / 2 / 3 / 4 / 5

    public ServiceRating(int userId, int staffId, int bookingId, String userName, String ratingMessage, int ratingStar) {
        this.userId = userId;
        this.staffId = staffId;
        this.bookingId = bookingId;
        this.userName = userName;
        this.ratingMessage = ratingMessage;
        this.ratingStar = ratingStar;
    }
}
