package com.assign.EmployeeMicroService.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponseDTO {

	public String employeeName;
	public String email;
	public Double salary;
	
	
	public DepartmentDTO deptDTO;
}
