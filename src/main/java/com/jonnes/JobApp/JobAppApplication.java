package com.jonnes.JobApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JobAppApplication {

	public static void main(String[] args) {
		System.out.println("running");
		SpringApplication.run(JobAppApplication.class, args);
	}

}
