package com.quadstacksolutions.lebastardo_food;

import org.springframework.boot.SpringApplication;

public class TestLebastardoFoodApplication {

	public static void main(String[] args) {
		SpringApplication.from(LebastardoFoodApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
