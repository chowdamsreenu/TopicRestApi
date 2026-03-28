package com.topic.topic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
	    "com.topic.topic",
	    "com.topic.service",
	    "com.topic.controller",
	    "com.topic.repository"
	})
public class TopicApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TopicApiApplication.class, args);
	}

}
