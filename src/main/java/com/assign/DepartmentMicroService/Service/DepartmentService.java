package com.assign.DepartmentMicroService.Service;

import java.util.List;
import java.util.Optional;


import org.springframework.http.ResponseEntity;

import com.assign.DepartmentMicroService.Entity.Department;

public interface DepartmentService {

	public void adddept(Department dept);
	public List<Department> getAllDept();
	
	public Optional<Department> getDeptBId(Integer Id);
	
	public void deletedept(Integer id);
	
	public ResponseEntity<?> updatedept(Integer id,Department dept);
	
	public ResponseEntity<?> getDeptByName(String name);
	
	public ResponseEntity<?> getDeptByLocation(String location);
}
