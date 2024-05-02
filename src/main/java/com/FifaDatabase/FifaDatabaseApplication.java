package com.FifaDatabase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("com.FifaDatabase")
public class FifaDatabaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(FifaDatabaseApplication.class, args);
	}

}
