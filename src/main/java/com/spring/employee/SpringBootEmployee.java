package com.spring.employee;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootEmployee {
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBootEmployee.class, args);
		System.out.println("Employee Service is running...");
	}

}
