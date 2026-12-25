package com.assign.EmployeeMicroService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.EmployeeMicroService.Entity.Employee;

@Repository

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	Employee findEmployeeByEmail(String email);

	Employee findEmployeeBySalary(Double salary);

	Employee findEmployeeByEmployeeName(String name);

}
