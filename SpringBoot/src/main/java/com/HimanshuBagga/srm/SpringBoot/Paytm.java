package com.HimanshuBagga.srm.SpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;


//@Service
//@RestController
//@Repository
//@Controller
@Component
// @Primary // used when there are more than 1 bean
@ConditionalOnProperty(name="payment.provider" , havingValue="Paytm")
public class Paytm implements PAYMENTSERVICES{

    @Override
    public String pay() {
        String payment = "Paytm Payemnt";
        System.out.println("Patment from: " + payment);
        return payment;
    }
}
