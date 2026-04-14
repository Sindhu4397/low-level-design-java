package com.sindhuja.lld.parkinglotdesign.Strategy;

import com.sindhuja.lld.parkinglotdesign.Models.ParkingSpot;

import java.util.List;

public class NearestSpotStrategy implements SpotAssignmentStrategy{
    public ParkingSpot assignSpot(List<ParkingSpot> spots){
        for(ParkingSpot spot: spots){
            if(!spot.isOccupied()){
                return spot;
            }
        }
        return null;
    }
}
