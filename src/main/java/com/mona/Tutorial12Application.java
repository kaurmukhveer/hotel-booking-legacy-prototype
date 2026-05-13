package com.mona;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.mona")
public class Tutorial12Application {

	public static void main(String[] args) {
		SpringApplication.run(Tutorial12Application.class, args);
	}

}
