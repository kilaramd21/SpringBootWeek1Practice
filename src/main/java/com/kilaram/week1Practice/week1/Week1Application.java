package com.kilaram.week1Practice.week1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Week1Application implements CommandLineRunner {

	@Autowired
	private PaymentService paymentService;


	@Autowired
	private PaymentService paymentService1;

	@Autowired
	private PaymentService paymentService2;

	public static void main(String[] args) {
		SpringApplication.run(Week1Application.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		//paymentService.pay();
		System.out.println(paymentService1.hashCode());
		System.out.println(paymentService2.hashCode());

		paymentService1.pay();
		paymentService1.pay();
	}
}
