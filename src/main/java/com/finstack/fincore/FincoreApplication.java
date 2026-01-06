package com.finstack.fincore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
@ComponentScan("com.finstack.fincore.controllers, com.finstack.fincore.service")
public class FincoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(FincoreApplication.class, args);
	}

}
