package com.sindhuja.lld.parkinglotdesign.Payment;

public class CashPayment implements Payment{
    public void pay(double amount){
        System.out.println("Amount paid in cash:" + amount);
    }
}
