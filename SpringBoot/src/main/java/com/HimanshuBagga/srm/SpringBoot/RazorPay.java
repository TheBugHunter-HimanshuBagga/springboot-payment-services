package com.HimanshuBagga.srm.SpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component // spring scans and create bean and stores it
@ConditionalOnProperty(name="payment.provider" , havingValue = "RazorPay")
public class RazorPay implements PAYMENTSERVICES{
    @Override
    public String pay(){
        String payment = "RazorPay Payemnt";
        System.out.println("Patment from: " + payment);
        return payment;
    }
}
