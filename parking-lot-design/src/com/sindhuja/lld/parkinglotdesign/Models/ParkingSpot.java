package com.sindhuja.lld.parkinglotdesign.Models;

import com.sindhuja.lld.parkinglotdesign.Enums.ParkingType;

public class ParkingSpot {
    private int parkingSpotId;
    private ParkingType type;
    private boolean isOccupied;

    public ParkingSpot(int parkingSpotId, ParkingType type){
        this.parkingSpotId = parkingSpotId;
        this.type = type;
        this.isOccupied = false;
    }

    public int getParkingSpotId() {
        return parkingSpotId;
    }

    public void setParkingSpotId(int parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
    }

    public ParkingType getType() {
        return type;
    }

    public void setType(ParkingType type) {
        this.type = type;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }
}
