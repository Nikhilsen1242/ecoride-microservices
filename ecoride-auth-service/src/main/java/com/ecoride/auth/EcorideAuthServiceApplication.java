package com.ecoride.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class EcorideAuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcorideAuthServiceApplication.class, args);
	}

}
