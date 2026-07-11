package it.mealblocks.mealblocks_api;

import org.springframework.boot.SpringApplication;

public class TestMealblocksApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(MealblocksApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
