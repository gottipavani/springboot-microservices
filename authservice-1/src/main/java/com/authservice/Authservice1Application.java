package com.authservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Authservice1Application {

	public static void main(String[] args) {
		SpringApplication.run(Authservice1Application.class, args);
	}

}
