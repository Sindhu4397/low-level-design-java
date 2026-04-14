package com.sindhuja.lld.nullobjectpattern;

public class Car implements Vehicle {

    @Override
    public int getSeatingCapacity() {
        return 40;
    }

    @Override
    public int getTankCapacity() {
        return 5;
    }

}
