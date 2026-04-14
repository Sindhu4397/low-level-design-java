package com.sindhuja.lld.parkinglotdesign.Payment;

import com.sindhuja.lld.parkinglotdesign.Enums.PaymentType;

public class PaymentFactory {
    public static Payment getPayment(PaymentType type){
        switch(type){
            case CASH: return new CashPayment();
            case CARD: return new CardPayment();
            default: throw new IllegalArgumentException("Invalid Payment Type");
        }
    }
}
