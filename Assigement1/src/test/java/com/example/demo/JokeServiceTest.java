package com.example.demo;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import com.service.JokeService;

import io.micrometer.core.instrument.Timer;
import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;
import jakarta.validation.constraints.AssertTrue;

@SpringBootTest
public class JokeServiceTest {
	@Autowired
	private JokeService jokeService;
	@Autowired
	private RestTemplate restTemplate;
	
	private MockRestServiceServer mockServer;
	@BeforeEach
	void setup() {
		mockServer= MockRestServiceServer.createServer(restTemplate);
		
	}
	@Test
	void shouldReturnMockedJoke() {
		PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        Timer timer = registry.timer("application.process.time");  
        timer.record(()->{
		mockServer.expect(requestTo("https://api.chucknorris.io/jokes/random"))
		.andRespond(withSuccess("{\"value\":\"Funny joke\"}",
				MediaType.APPLICATION_JSON));
		String result=jokeService.getJoke();
		assertTrue(result.contains("Funny joke"));
        });
        System.out.println(registry.scrape());
	}
	

}
