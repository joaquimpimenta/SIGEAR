package com.api.atas_reuniao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AtasReuniaoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AtasReuniaoApplication.class, args);
	}

}
