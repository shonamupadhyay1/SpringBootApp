package com.codingshuttle.youtube.learningSpringBootApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication//component scanning
public class LearningSpringBootAppApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(LearningSpringBootAppApplication.class, args);
	}

private final paymentservice paymentservice;
	public LearningSpringBootAppApplication(paymentservice paymentservice){
		this.paymentservice=paymentservice;
	}

	@Override
	public void run(String... args) throws Exception{
	String payment=paymentservice.pay();
		System.out.println("Payment done:"+payment);
	}

}
