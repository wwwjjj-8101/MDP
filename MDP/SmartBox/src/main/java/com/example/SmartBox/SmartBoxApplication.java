package com.example.SmartBox;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SmartBoxApplication {
	public static void main(String[] args) {
		SpringApplication.run(SmartBoxApplication.class, args);
	}
}
