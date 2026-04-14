package com.sindhuja.lld.parkinglotdesign.Strategy;

import com.sindhuja.lld.parkinglotdesign.Models.ParkingSpot;

import java.util.List;

public interface SpotAssignmentStrategy {
    ParkingSpot assignSpot(List<ParkingSpot> spots);
}
