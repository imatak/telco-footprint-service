package com.example.telco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.example.telco")
public class TelcoApplication {

	public static void main(String[] args) {
		SpringApplication.run(TelcoApplication.class, args);
	}

}
