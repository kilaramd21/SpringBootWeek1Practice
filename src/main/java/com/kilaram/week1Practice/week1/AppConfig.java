package com.kilaram.week1Practice.week1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    //how bean is created it is overriding component annotation
    @Bean
    @Scope("prototype")
    public PaymentService paymentService() {
        // more logic(advantage from annotation before creating bean we can write some code)
        return new PaymentService();
    }
}
