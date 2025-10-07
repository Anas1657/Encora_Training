package com.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Configuration
public class JokeService {
	
	private final RestTemplate restTemplate ;
	public JokeService(RestTemplate restTemplate) {
		this.restTemplate=restTemplate;
		// TODO Auto-generated constructor stub
	}
	
	 
	public String getJoke() {
		String response=restTemplate.getForObject("https://api.chucknorris.io/jokes/random",String.class);
		return response;
	}
	

}
