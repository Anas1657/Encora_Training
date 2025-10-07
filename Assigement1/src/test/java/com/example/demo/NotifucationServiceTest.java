package com.example.demo;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.service.NotificationService;

import io.micrometer.core.instrument.Timer;
import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;

@ExtendWith(MockitoExtension.class)
public class NotifucationServiceTest {
	
	private final NotificationService service= new NotificationService();
	@Test
	void shouldSendEmailAsyncSuccessfully() throws InterruptedException, ExecutionException, TimeoutException {
		PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        Timer timer = registry.timer("application.process.time");  
        timer.record(()->{
		CompletableFuture<String> future=service.sendEmailAsyc("test@example.com");
		String result="";
		try {
			result = future.get(1,TimeUnit.SECONDS);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		assertEquals("Email sent to test@example.com",result);
        });
        System.out.println(registry.scrape());
		
	}

}
