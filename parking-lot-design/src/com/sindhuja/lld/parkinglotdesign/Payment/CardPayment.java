package com.sindhuja.lld.parkinglotdesign.Payment;

public class CardPayment implements Payment{
    public void pay(double amount){
        System.out.println("Amount paid in card:" + amount);
    }
}
