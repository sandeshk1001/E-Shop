package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
@CrossOrigin(origins = "http://localhost:3000")
public class ShopMainApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopMainApplication.class, args);
		System.out.println("Application started");
	}

}
