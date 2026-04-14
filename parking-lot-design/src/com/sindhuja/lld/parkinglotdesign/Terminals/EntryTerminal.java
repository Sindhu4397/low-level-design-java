package com.sindhuja.lld.parkinglotdesign.Terminals;

import com.sindhuja.lld.parkinglotdesign.Models.Ticket;

public class EntryTerminal {
    private String terminalId;
    public EntryTerminal(String terminalId){
        this.terminalId = terminalId;
    }

    public Ticket generateTicket(){
        return ParkingLot.getInstance().assignParkingSpot();
    }
}
