package com.example.movie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MovieApplication { // 이름이 MovieApplication일 수도 있음 (상관없음)

	public static void main(String[] args) {
		SpringApplication.run(MovieApplication.class, args);
	}

}