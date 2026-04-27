package com.example.oderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class OderserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OderserviceApplication.class, args);
	}
	
	@Bean
	public RestTemplate abc() {
		return new RestTemplate();
	}

}
