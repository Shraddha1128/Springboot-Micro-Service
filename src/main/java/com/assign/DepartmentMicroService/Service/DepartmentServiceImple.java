package com.assign.DepartmentMicroService.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.assign.DepartmentMicroService.Entity.Department;
import com.assign.DepartmentMicroService.Repository.DepartmentRepository;

@Service
public class DepartmentServiceImple implements DepartmentService {
	
	@Autowired
	private DepartmentRepository deptrepo;

	@Override
	public void adddept(Department dept) {
		deptrepo.save(dept);		
	}

	@Override
	public List<Department> getAllDept() {
		// TODO Auto-generated method stub
		return deptrepo.findAll();
	}

	@Override
	public Optional<Department> getDeptBId(Integer Id) {
		
		return deptrepo.findById(Id);
	}

	@Override
	public void deletedept(Integer id) {
		deptrepo.deleteById(id);
		}

	
	@Override
	public ResponseEntity<?> updatedept(Integer id, Department dept) {

	    Department d = deptrepo.findById(id).orElse(null);

	    if (d == null) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body("Department not found");
	    }

	    if (dept.getDepartmentName() != null) {
	        d.setDepartmentName(dept.getDepartmentName());
	    }

	    if (dept.getLocation() != null) {
	        d.setLocation(dept.getLocation());
	    }

	    Department updated = deptrepo.save(d);

	    return ResponseEntity.ok(updated);
	}

	@Override
	public ResponseEntity<?> getDeptByName(String name) {
		// TODO Auto-generated method stub
		List<Department> dept = deptrepo.findDepartmentByDepartmentName(name);
		if(dept.isEmpty())
		{
			 return ResponseEntity
		                .status(HttpStatus.NOT_FOUND)
		                .body("Department not found");
		}
		
		return ResponseEntity.ok(dept);
	}

	@Override
	public ResponseEntity<?> getDeptByLocation(String location) {

	    List<Department> dept =	deptrepo.findDepartmentByLocation(location);

	    if (dept.isEmpty()) {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body("Department not found");
	    }

	    return ResponseEntity.ok(dept);
	}
	

}
