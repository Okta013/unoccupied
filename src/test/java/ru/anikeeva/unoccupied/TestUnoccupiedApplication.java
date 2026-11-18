package ru.anikeeva.unoccupied;

import org.springframework.boot.SpringApplication;

public class TestUnoccupiedApplication {

	public static void main(String[] args) {
		SpringApplication.from(UnoccupiedApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
