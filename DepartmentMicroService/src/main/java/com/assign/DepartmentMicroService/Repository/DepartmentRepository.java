package com.assign.DepartmentMicroService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.DepartmentMicroService.Entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer>{

	

	List<Department> findDepartmentByLocation(String location);

	List<Department> findDepartmentByDepartmentName(String name);

}
