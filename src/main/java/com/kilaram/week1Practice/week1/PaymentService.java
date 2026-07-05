package com.kilaram.week1Practice.week1;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void pay() {
        System.out.println("Paying...");
    }

    @PostConstruct
    public void afterInit() {
        //post init logic
        System.out.println("Before paying.");
    }

    @PreDestroy
    public void beforeDestroy() {
        //cleanup logic
        System.out.println("After payment is done");
    }
}
