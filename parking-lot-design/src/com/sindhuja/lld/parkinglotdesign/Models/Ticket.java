package com.sindhuja.lld.parkinglotdesign.Models;
import java.time.LocalDateTime;
import com.sindhuja.lld.parkinglotdesign.Enums.ParkingType;

public class Ticket {
    private int id;
    private ParkingSpot spot;
    private ParkingType type;
    private LocalDateTime issueTime;

    public Ticket(int id, ParkingSpot spot, ParkingType type, LocalDateTime issueTime) {
        this.id = id;
        this.spot = spot;
        this.type = type;
        this.issueTime = issueTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public void setSpot(ParkingSpot spot) {
        this.spot = spot;
    }

    public ParkingType getType() {
        return type;
    }

    public void setType(ParkingType type) {
        this.type = type;
    }

    public LocalDateTime getIssueTime() {
        return issueTime;
    }

    public void setIssueTime(LocalDateTime issueTime) {
        this.issueTime = issueTime;
    }
}

