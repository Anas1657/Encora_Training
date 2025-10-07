package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import com.controller.DemoController;

import io.micrometer.core.instrument.Timer;
import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;

@WebMvcTest(DemoController.class)
public class GlobalExceptionHandlerTest {
	@Autowired
	private MockMvc mockMvc;
	@Test
	void shouldReturnNotFoundForMissingUser() throws Exception{
		PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        Timer timer = registry.timer("application.process.time");  
        timer.record(()->{
		try {
			mockMvc.perform(get("/api/find/1"))
			.andExpect(status().isNotFound())
			.andExpect(content().string("User not found"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        });
        System.out.println(registry.scrape());
	}
	

}
