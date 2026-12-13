package com.uristok;

import org.springframework.boot.SpringApplication;

public class TestUristokyApplication {

	public static void main(String[] args) {
		SpringApplication.from(UristokyApplication::main).with(TestcontainersConfiguration.class).run(args);
	}
}
