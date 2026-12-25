package com.assign.DepartmentMicroService.Controller;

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

import com.assign.DepartmentMicroService.Entity.Department;
import com.assign.DepartmentMicroService.Service.DepartmentService;

@RestController
@RequestMapping("/api")
public class DepartmentController {

	@Autowired
	public DepartmentService deptservice;
	
	@PostMapping("/departments")
	public String addDepts(@RequestBody Department dept)
	{
		deptservice.adddept(dept);
		return "Departments Added Successfully";
	}
	@GetMapping("/departments")
	public List<Department> getAllDepatment()
	{
		return deptservice.getAllDept();
	}
	
	@GetMapping("/departments/{id}")
	public Optional<Department> getDepartmentById(@PathVariable Integer id)
	{
		return deptservice.getDeptBId(id);
	}
	
	@DeleteMapping("/departments/{id}")
	public String deletedepartmentById(@PathVariable Integer id)
	{
		deptservice.deletedept(id);
		return "Delete Department Successfully";
	}
	
	@PutMapping("/departments/{id}")
	public ResponseEntity<?> updateDepartmentById(@PathVariable Integer id, @RequestBody Department dept)
	{
		return deptservice.updatedept(id, dept);
	}
	
	@GetMapping("/departments/deptname/{name}")
	public ResponseEntity<?> getDepartmentByName(@PathVariable String name)
	{
		return deptservice.getDeptByName(name);
	}
	@GetMapping("/departments/deptloc/{location}")
	public ResponseEntity<?> getDepartmentByLocation(@PathVariable String location)
	{
		return deptservice.getDeptByLocation(location);
	}
}
