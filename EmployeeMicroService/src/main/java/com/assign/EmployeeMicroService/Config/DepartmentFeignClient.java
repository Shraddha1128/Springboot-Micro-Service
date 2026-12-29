package com.assign.EmployeeMicroService.Config;

import org.apache.http.HttpHeaders;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.assign.EmployeeMicroService.dto.DepartmentDTO;

@FeignClient(
		name="DEPARTMENT-SERVICE",
		url="http://localhost:8081")
public interface DepartmentFeignClient {

	
	@GetMapping("/api/departments/{id}")
	public DepartmentDTO getDepartmentById(@PathVariable Integer id,@RequestHeader(HttpHeaders.AUTHORIZATION) String  authHeader);
	
	
	
}
