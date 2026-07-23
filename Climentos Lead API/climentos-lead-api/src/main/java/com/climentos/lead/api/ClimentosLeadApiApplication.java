package com.climentos.lead.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.climentos.lead.api.email.EmailProperties;

@SpringBootApplication
@EnableConfigurationProperties(EmailProperties.class)
public class ClimentosLeadApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClimentosLeadApiApplication.class, args);
	}

}
