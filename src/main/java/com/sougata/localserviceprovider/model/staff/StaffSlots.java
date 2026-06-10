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
public class StaffSlots {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int slotId;
    private int staffId;
    private String bookingDate;
    private Boolean slot1;//10:00am - 12:00pm
    private Boolean slot2;//12:00pm - 02:00pm
    private Boolean slot3;//02:00pm - 04:00pm
    private Boolean slot4;//04:00pm - 06:00pm
    private Boolean slot5;//06:00pm - 08:00pm

    public StaffSlots(int staffId, String bookingDate, Boolean slot1, Boolean slot2, Boolean slot3, Boolean slot4, Boolean slot5) {
        this.staffId = staffId;
        this.bookingDate = bookingDate;
        this.slot1 = slot1;
        this.slot2 = slot2;
        this.slot3 = slot3;
        this.slot4 = slot4;
        this.slot5 = slot5;
    }
}
