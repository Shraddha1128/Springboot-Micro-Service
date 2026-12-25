package com.assign.EmployeeMicroService.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assign.EmployeeMicroService.Entity.Employee;
import com.assign.EmployeeMicroService.Service.EmployeeService;
import com.assign.EmployeeMicroService.dto.EmployeeResponseDTO;

@RestController
@RequestMapping("/api")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeservice;
	
	@GetMapping("/employees")
	public List<Employee> getAllEmployees()
	{
		return employeeservice.getAllEmp();
	}
	
	@PostMapping("/employees")
	public String addEMployees(@RequestBody Employee emp)
	{
		employeeservice.addEmployee(emp);
		return "Employees added successfully";
	}
	
	@GetMapping("/employees/{id}")
	public Optional<Employee> getEmployeeById(@PathVariable Integer id)
	{
		return employeeservice.getEmpById(id);
	}
	
	@DeleteMapping("/employees/{id}")
	public String deleteEMployeeById(@PathVariable Integer id)
	{
		employeeservice.deleteEmpById(id);
		return "Deleted Employee Succcessfully";
	}
	
	@PutMapping("/employees/{id}")
	public ResponseEntity<?> updateEmployeeByID(@PathVariable Integer id, @RequestBody Employee emp)
	{
		return employeeservice.updateEmp(id, emp);
	}
	
	@GetMapping("/employees/email/{emial}")
	public ResponseEntity<?> getEMployeeByEmail(@PathVariable String emial)
	{
		return employeeservice.getEmpByEmail(emial);
	}
	
	@GetMapping("/employees/empname/{name}")
	public ResponseEntity<?> getEMployeeByName(@PathVariable String name)
	{
		return employeeservice.getEmpByName(name);
	}
	
	@GetMapping("/employees/empsalary/{salary}")
	public ResponseEntity<?> getEMployeeByName(@PathVariable Double salary)
	{
		return employeeservice.getEmpBySalary(salary);
	}
	
	@GetMapping("/employees/dept/{id}")
	public ResponseEntity<?> getEmployeeWithDepartmentByEMPID(@PathVariable Integer id)
	{
		return employeeservice.getEmployeeWithDepartment(id);
	}
	
	@GetMapping("/employees/dept")
	public List<EmployeeResponseDTO> getAllEmployeeWithDepartment()
	{
		return employeeservice.getAllEmployeesWithDepartment();
	}
}

