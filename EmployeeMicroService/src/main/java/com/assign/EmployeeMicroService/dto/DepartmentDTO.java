package com.assign.EmployeeMicroService.dto;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {


	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public Integer departmentid;
	
	public String departmentName;
	public String location;
}
