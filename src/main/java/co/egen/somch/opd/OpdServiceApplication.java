package co.egen.somch.opd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients("co.egen.somch.opd")
@EnableDiscoveryClient
public class OpdServiceApplication {
	
	public static void main(String[] args) {
		SpringApplication.run(OpdServiceApplication.class, args);
	}



	
}
