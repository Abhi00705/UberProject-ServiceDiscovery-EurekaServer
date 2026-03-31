package com.example.UberProject_UberServeDiscovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class UberProjectUberServeDiscoveryApplication {

	public static void main(String[] args) {
		SpringApplication.run(UberProjectUberServeDiscoveryApplication.class, args);
	}

}
