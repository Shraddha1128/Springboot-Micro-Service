package com.assign.EmployeeMicroService.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.assign.EmployeeMicroService.Entity.Employee;
import com.assign.EmployeeMicroService.dto.DepartmentDTO;
import com.assign.EmployeeMicroService.dto.EmployeeResponseDTO;

public interface EmployeeService {

	public void addEmployee(Employee emp);
	public List<Employee> getAllEmp();
	
	public Optional<Employee> getEmpById(Integer id);
	public void deleteEmpById(Integer id);
	
	public ResponseEntity<?> updateEmp(Integer id, Employee emp);
	
	public ResponseEntity<?> getEmpByEmail(String email);
	
	public ResponseEntity<?> getEmpBySalary(Double salary);
	
	public ResponseEntity<?> getEmpByName(String name);
	
	public ResponseEntity<?> getEmployeeWithDepartment(Integer employeeId);
	
	public List<EmployeeResponseDTO> getAllEmployeesWithDepartment();
	
	public String getDeptNameByIdusingresttemplate(Integer id, String authHeader);
	
	public DepartmentDTO getEmployeesWithDepartmentusingRestClient(Integer employeeId, String authHeader);
	
	public List<EmployeeResponseDTO> getAllEmployeesWithDepartmentusingRestClient(String authHeader);
	
	public String getLocationById(Integer id, String authHeader);
	
	public List<String> getDeptNameByIdusingfeigh(Integer id, String authHeader);
	public DepartmentDTO getEmployeesWithDepartmentusingOpenFeign(Integer employeeId, String authHeader);
}
