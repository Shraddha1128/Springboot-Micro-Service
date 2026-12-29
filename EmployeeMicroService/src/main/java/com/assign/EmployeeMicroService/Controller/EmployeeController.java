package com.assign.EmployeeMicroService.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assign.EmployeeMicroService.Entity.Employee;
import com.assign.EmployeeMicroService.Service.EmployeeService;
import com.assign.EmployeeMicroService.dto.DepartmentDTO;
import com.assign.EmployeeMicroService.dto.EmployeeResponseDTO;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeservice;
	
	@GetMapping
	public List<Employee> getAllEmployees()
	{
		return employeeservice.getAllEmp();
	}
	
	@PostMapping
	public String addEMployees(@RequestBody Employee emp)
	{
		employeeservice.addEmployee(emp);
		return "Employees added successfully";
	}
	
	@GetMapping("/{id}")
	public Optional<Employee> getEmployeeById(@PathVariable Integer id)
	{
		return employeeservice.getEmpById(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteEMployeeById(@PathVariable Integer id)
	{
		employeeservice.deleteEmpById(id);
		return "Deleted Employee Succcessfully";
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateEmployeeByID(@PathVariable Integer id, @RequestBody Employee emp)
	{
		return employeeservice.updateEmp(id, emp);
	}
	
	@GetMapping("/email/{emial}")
	public ResponseEntity<?> getEMployeeByEmail(@PathVariable String emial)
	{
		return employeeservice.getEmpByEmail(emial);
	}
	
	@GetMapping("/empname/{name}")
	public ResponseEntity<?> getEMployeeByName(@PathVariable String name)
	{
		return employeeservice.getEmpByName(name);
	}
	
	@GetMapping("/empsalary/{salary}")
	public ResponseEntity<?> getEMployeeByName(@PathVariable Double salary)
	{
		return employeeservice.getEmpBySalary(salary);
	}
	
	@GetMapping("/dept/{id}")
	public ResponseEntity<?> getEmployeeWithDepartmentByEMPID(@PathVariable Integer id)
	{
		return employeeservice.getEmployeeWithDepartment(id);
	}
	
	@GetMapping("/dept")
	public List<EmployeeResponseDTO> getAllEmployeeWithDepartment()
	{
		return employeeservice.getAllEmployeesWithDepartment();
	}
	@GetMapping("/deptname/{id}")
	public String getDepartmentNamebyId(@PathVariable Integer id, @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader)
	{
		return employeeservice.getDeptNameByIdusingresttemplate(id, authHeader);
	}
	
	//Becuase we have added security in dept micro service we hould use requestheader so that it will not give 401 error
	@GetMapping("/deptclient/{id}")
	public DepartmentDTO getEmployeeWithDepartmentByEMPIDUsingRestClient(
	        @PathVariable Integer id,
	        @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
	    return employeeservice.getEmployeesWithDepartmentusingRestClient(id, authHeader);
	}
	
	@GetMapping("/deptloc/{id}")
	public String getDepartmentByEMployeeId(@PathVariable Integer id, @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader)
	{
		return employeeservice.getLocationById(id, authHeader);
	}
	
	
	@GetMapping("/deptclient")
	public List<EmployeeResponseDTO> getAllEmployeeWithDepartmentusingRestCLient(@RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader)
	{
		return employeeservice.getAllEmployeesWithDepartmentusingRestClient(authHeader);
	}
	
	@GetMapping("/feign/dept/{id}")
	public DepartmentDTO getEmployeeWithDepartmentByEMPIDusingfeign(@PathVariable Integer id, @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader)
	{
		return employeeservice.getEmployeesWithDepartmentusingOpenFeign(id, authHeader);
	}
	
	@GetMapping("/deptnamefe/{id}")
	public List<String> getDepartmentNamebyIdf(@PathVariable Integer id, @RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader)
	{
		return employeeservice.getDeptNameByIdusingfeigh(id, authHeader);
	}
	
	
	
}
 
