package com.assign.EmployeeMicroService.Security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

	@Bean
	public UserDetailsManager userdetailsmanager(DataSource datasource)
	{
		JdbcUserDetailsManager jdbcuserdetailsmanager = new JdbcUserDetailsManager(datasource);
		jdbcuserdetailsmanager.setUsersByUsernameQuery("select userid,password,active from  employeedeptmgt.members where userid=?");
		jdbcuserdetailsmanager.setAuthoritiesByUsernameQuery("select userid, role from  employeedeptmgt.roles where userid=?");
		return jdbcuserdetailsmanager;
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)
	{
		http.authorizeHttpRequests(configurer -> configurer
				.requestMatchers(HttpMethod.GET, "/api/employees/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/empname/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/deptclient/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/deptname/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/deptnamefe/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/deptloc/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/dept/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.GET, "/api/employees/feign/dept/**").hasAnyRole("ADMIN","MANAGER","EMPLOYEE")
				.requestMatchers(HttpMethod.POST, "/api/employees/**").hasAnyRole("ADMIN","MANAGER")
				.requestMatchers(HttpMethod.PUT, "/api/employees/**").hasAnyRole("ADMIN","MANAGER")
				.requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN")
				);
		http.httpBasic(Customizer.withDefaults());
		http.csrf(csrf->csrf.disable());
		return http.build();
	}
}
