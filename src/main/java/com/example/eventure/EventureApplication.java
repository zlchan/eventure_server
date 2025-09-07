package com.example.eventure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class EventureApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventureApplication.class, args);
	}

}
