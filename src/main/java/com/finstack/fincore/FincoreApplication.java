package com.finstack.fincore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.finstack.fincore.repositories")
@ComponentScan("com.finstack.fincore.*, com.finstack.fincore.service, com.finstack.fincore.config, com.finstack.fincore.repositories")
public class FincoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(FincoreApplication.class, args);
	}

}
