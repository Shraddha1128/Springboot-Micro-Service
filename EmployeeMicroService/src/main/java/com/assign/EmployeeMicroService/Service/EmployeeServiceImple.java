package com.assign.EmployeeMicroService.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.assign.EmployeeMicroService.Entity.Employee;
import com.assign.EmployeeMicroService.Repository.EmployeeRepository;
import com.assign.EmployeeMicroService.dto.DepartmentDTO;
import com.assign.EmployeeMicroService.dto.EmployeeResponseDTO;

@Service

public class EmployeeServiceImple implements EmployeeService {
	
	@Autowired
	private EmployeeRepository emprepo;
	
	@Autowired
	private RestTemplate resttemplate;

	@Override
	public void addEmployee(Employee emp) {
		emprepo.save(emp);		
	}

	@Override
	public List<Employee> getAllEmp() {
		
		return emprepo.findAll();
	}

	@Override
	public Optional<Employee> getEmpById(Integer id) {
		// TODO Auto-generated method stub
		return emprepo.findById(id);
	}

	@Override
	public void deleteEmpById(Integer id) {
		emprepo.deleteById(id);
	}

	@Override
	public ResponseEntity<?> updateEmp(Integer id, Employee emp) {
		
		Employee emps = emprepo.getReferenceById(id);
		if(emps == null)
		{
			ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not FOund");
		}
		if(emp!= null)
		{
			if(emp.getEmployeeName() != null)
			{
				emps.setEmployeeName(emp.getEmployeeName());
			}
			if(emp.getEmail() != null)
			{
				emps.setEmail(emp.getEmail());
			}
			if(emp.getSalary() != null)
			{
				emps.setSalary(emp.getSalary());
			}
			if(emp.getDepartmentId() != null)
			{
				emps.setDepartmentId(emp.getDepartmentId());			
			}
			
			return ResponseEntity.ok(emps);
		}		
		return null;
	}

	@Override
	public ResponseEntity<?> getEmpByEmail(String email) {
		
		Employee emps = emprepo.findEmployeeByEmail(email);
		if(emps == null)
		{
			ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not FOund");
		}
		return ResponseEntity.ok(emps);
	}

	@Override
	public ResponseEntity<?> getEmpBySalary(Double salary) {

		Employee emps = emprepo.findEmployeeBySalary(salary);
		if(emps == null)
		{
			ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not FOund");
		}
		return ResponseEntity.ok(emps);
	}

	@Override
	public ResponseEntity<?> getEmpByName(String name) {
		Employee emps = emprepo.findEmployeeByEmployeeName(name);
		if(emps == null)
		{
			ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not FOund");
		}
		return ResponseEntity.ok(emps);
	}

	@Override
	public ResponseEntity<?> getEmployeeWithDepartment(Integer employeeId) {
		
		Employee emps = emprepo.getReferenceById(employeeId);
		if(emps == null)
		{
			ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not FOund");
		}
		Integer deptid = emps.getDepartmentId();
		DepartmentDTO dept = resttemplate.getForObject("http://localhost:8081/api/departments/"+deptid, DepartmentDTO.class );
		
		return ResponseEntity.ok(dept);
	}

	@Override
	public List<EmployeeResponseDTO> getAllEmployeesWithDepartment() {
		List<Employee> emp = emprepo.findAll();
		List<EmployeeResponseDTO> result = new ArrayList<>();
		for(Employee e : emp)
		{
			Employee emps = emprepo.getReferenceById(e.getEmployeeid());
			Integer deptid = emps.getDepartmentId();
			DepartmentDTO dept = resttemplate.getForObject("http://localhost:8081/api/departments/"+deptid, DepartmentDTO.class );
			EmployeeResponseDTO empd = new EmployeeResponseDTO();
			empd.setEmployeeName(emps.getEmployeeName());
			empd.setEmail(emps.getEmail());
			empd.setSalary(emps.getSalary());
		
			empd.setDeptDTO(dept);
			
			result.add(empd);
		}
		return result;
	}
	

}
