package com.codingshuttle.youtube.internalWorkingOfSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "rayzorpay")
public class RayzorpayPaymentService implements PaymentService {

    @Override
    public String pay(){
        String payment = "Rayzorpay Payment";
        System.out.println("Payment from: "+payment);
        return payment;
    }

}
