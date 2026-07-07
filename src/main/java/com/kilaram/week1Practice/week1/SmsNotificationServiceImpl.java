package com.kilaram.week1Practice.week1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary // if 2 components present ambiguity so make one of these as primary
@Component
@Qualifier("smsNotif")
//@ConditionalOnProperty(name = "notification.type", havingValue = "sms")// email bean will not be created
public class SmsNotificationServiceImpl implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sms sending... "+message);
    }
}
