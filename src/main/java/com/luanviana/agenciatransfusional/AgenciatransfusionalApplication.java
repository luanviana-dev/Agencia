package com.luanviana.agenciatransfusional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan("com.luanviana.agenciatransfusional.domain.entity")
public class AgenciatransfusionalApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgenciatransfusionalApplication.class, args);
	}

}
