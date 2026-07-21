package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = {"com.rg"})
@EnableJpaRepositories(basePackages = {"com.rg"})
@EntityScan("com.rg.msa1.model")
public class Msa7TeamApplication {

	public static void main(String[] args) {
		SpringApplication.run(Msa7TeamApplication.class, args);
	}

}
