package com.HimanshuBagga.srm.SpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.CommandLinePropertySource;

@SpringBootApplication// from here componentscan starts
public class Application implements CommandLineRunner {

	public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
	}
//    @Autowired // feild injection
//    private final RazorPay paymentServices;

//    public Application(RazorPay paymentServices) { //Constructor injection
//        this.paymentServices = paymentServices;
//    }

    private final PAYMENTSERVICES paymentServices;

    public Application(PAYMENTSERVICES paymentServices) {
        this.paymentServices = paymentServices;
    }

    @Override
    public void run(String... args) throws Exception {
        String payment = paymentServices.pay();
        System.out.println("Payment successful from : " + payment);
    }
}
// tight coupling as its dependent on just RazorPay for this issue we need beans to utilize bean we need constructor dependency injection
// Autoconfig helps String to become SpringBoot