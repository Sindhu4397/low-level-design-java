package com.sindhuja.lld.nullobjectpattern;

public class VehicleFactory {
    static Vehicle getVehicleObject(String typeOfVehicle){
        if("com.sindhuja.lld.nullobjectpattern.Car".equals(typeOfVehicle)){
            return new Car();
        }
        return new NullVehicle();
    }
}
