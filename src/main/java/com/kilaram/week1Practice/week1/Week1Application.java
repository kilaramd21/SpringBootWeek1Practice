package com.kilaram.week1Practice.week1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.LinkedHashMap;
import java.util.Map;

@SpringBootApplication
public class Week1Application implements CommandLineRunner {

//	@Autowired
	//final NotificationService notificationServiceObj  ;  //mutable which we dont wamt in prod
// we can make final after initialization we cannot cange it we use
//we want to send with both then remove conditiononproperty before doing
@Autowired
Map<String, NotificationService> notificationServiceMap = new LinkedHashMap<>();
	//intead of primary we can use qualifier
//	public Week1Application(//@Qualifier("emailNotif")
//							NotificationService notificationServiceObj) {
//        this.notificationServiceObj = notificationServiceObj; // constructor DI/// Preferred way
//  }
// cannot assign valur to a final variable we cant make null and it should be initialized immutable  - constructer injection

	public static void main(String[] args) {
		SpringApplication.run(Week1Application.class, args);

	}
//  auto configuration create extra beabs which we dd not defined beans are created or not-> defined on above class of auto configuration
	@Override
	public void run(String... args) throws Exception {
//        notificationServiceObj  = new SmsNotificationService();
//        notificationServiceObj.send("hello");//if email then we nwwd to cange code here which we dont wanr
       // notificationServiceObj.send("hello");
		for (var notificationService: notificationServiceMap.entrySet()) {
			System.out.println(notificationService.getKey());
			notificationService.getValue().send("Hello");
		}
	}
}
//env variable
//1.application.properties
//2.envvariables near run file select edit config(1st priority
//during runtime also we can change i dont know though
