package com.assign.EmployeeMicroService.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

	@Bean
	public RestClient restclient()
	{
		return RestClient.builder().build();
	}
}

//You cannot create a RestClient using new RestClient() because RestClient is an interface.
//
//Use RestClient.builder().build() instead.
//Why use Builder?
//- RestClient is an interface.
//- RestClient.builder() creates a builder.
//- .build() creates the actual RestClient instance.
//- @Bean registers that instance in the Spring container.