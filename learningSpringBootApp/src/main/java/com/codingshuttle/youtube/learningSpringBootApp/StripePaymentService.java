package com.codingshuttle.youtube.learningSpringBootApp;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

@Component
@ConditionalOnProperty(name="payment provider",havingValue = "stripe")
//@Service
//@RestController//ALL ARE META ANNOTATION OF COMPONENT
//@Repository
//@Controller
public class StripePaymentService implements paymentservice {

    @Override
    public String pay() {
        String payment="Stripe payment";
        System.out.println("paying from"+payment);
        return payment;
    }
}
