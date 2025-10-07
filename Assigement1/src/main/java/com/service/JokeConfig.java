package com.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class JokeConfig {
	@Bean
	public RestTemplate help() {
	return new RestTemplate();
	}
	
	

}
