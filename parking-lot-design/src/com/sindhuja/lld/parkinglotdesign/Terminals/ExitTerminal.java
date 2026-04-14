package com.sindhuja.lld.parkinglotdesign.Terminals;

import com.sindhuja.lld.parkinglotdesign.Enums.PaymentType;
import com.sindhuja.lld.parkinglotdesign.Models.Ticket;

public class ExitTerminal {
    private String terminalId;
    public ExitTerminal(String terminalId){
        this.terminalId = terminalId;
    }
    public void PayandExit(Ticket ticket, PaymentType paymentType){
        ParkingLot.getInstance().processPayment(ticket, paymentType);
    }
}
