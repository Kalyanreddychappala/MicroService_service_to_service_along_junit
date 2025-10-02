package org.in.apigw.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

@Configuration
public class AppConfig {
	@Value("${register.url}")
	private String registerUrl;
	@Value("${search.url}")
	private String searchUrl;
	
	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes().route("EmployeeRegistration",r->r.path("/employees")
				.and().method(HttpMethod.POST)
				.uri(registerUrl))
				.route("searchEmployee",r->r.path("/get/*")
						.and().method(HttpMethod.GET)
						.uri(searchUrl))
				.build();
	}
}
