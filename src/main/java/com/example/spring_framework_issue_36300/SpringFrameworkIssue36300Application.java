package com.example.spring_framework_issue_36300;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/")
public class SpringFrameworkIssue36300Application {

	public static void main(String[] args) {
		StringBuilder b = new StringBuilder();
		for (int i = 0; i < 70; i++) {
			b.append("application/type").append(i).append(",");
		}
		System.out.println(b.substring(0, b.length() - 1));
		SpringApplication.run(SpringFrameworkIssue36300Application.class, args);
	}

	@GetMapping
	Map<String, String> test() {
		return Map.of("version", "1.0.0");
	}

}
