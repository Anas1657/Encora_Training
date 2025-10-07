package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.controller.RegistrationController;

import io.micrometer.core.instrument.Timer;
import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;

@WebMvcTest(RegistrationController.class)
public class RegistrationControllerTest {
	@Autowired
	private MockMvc mockMvc;
	@Test
	void shouldFailValidation_whenAgeTooLow() throws Exception{
		PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        Timer timer = registry.timer("application.process.time");  
        timer.record(()->{
		String json="{\"name\": \"Tom\",\"age\": 12}";
		
		try {
			mockMvc.perform(post("/register")
					.contentType(MediaType.APPLICATION_JSON)
					.content(json))
					.andExpect(status().isBadRequest());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        });
        System.out.println(registry.scrape());
		
	}

}
