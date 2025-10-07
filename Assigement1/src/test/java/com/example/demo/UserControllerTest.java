package com.example.demo;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.controller.UserController;
import com.model.User;
import com.repository.UserRepository;

import io.micrometer.core.instrument.Timer;
import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;

@WebMvcTest(UserController.class)
//@AutoConfigureMockMvc
public class UserControllerTest {
	@Autowired
	
	private MockMvc mockMvc;
	@MockBean
	private UserRepository repository;
	@Test
	void shouldReturnUser_whenExists() throws Exception{
		PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        Timer timer = registry.timer("application.process.time");  
        timer.record(()->{
		when(repository.findById(1L)).thenReturn(Optional.of(new User(1L,"Alice")));
		try {
			mockMvc.perform(get("/users/1"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.name").value("Alice"));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}});
        System.out.println(registry.scrape());
	}
}
