package com.codingshuttle.youtube.learningSpringBootApp;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="payment provider",havingValue = "razorpay")
public class RazorpayPaymentservice implements paymentservice{
    @Override
    public String pay(){
        String payment="Razorpay Payment";
        System.out.println("Payment from:"+payment);
        return payment;
    }
}
