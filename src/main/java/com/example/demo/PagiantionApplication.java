package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PagiantionApplication {

	public static void main(String[] args) {
		SpringApplication.run(PagiantionApplication.class, args);
	}

}
