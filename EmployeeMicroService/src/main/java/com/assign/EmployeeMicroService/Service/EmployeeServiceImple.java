package com.assign.EmployeeMicroService.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import com.assign.EmployeeMicroService.Config.DepartmentFeignClient;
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

	@Autowired
	private RestClient restclient;
	
//	Remember the difference:
//		- RestTemplate: Uses methods like getForObject(), postForObject(), exchange().
//		- RestClient: Uses a fluent API with get(), post(), uri(), retrieve().	

	
	public DepartmentDTO getEmployeesWithDepartmentusingRestClient(Integer employeeId, String authHeader) {
	    // same employee lookup and null check as before
		Employee employee = emprepo.getReferenceById(employeeId);
		Integer deptId = employee.getDepartmentId();
	    return restclient.get()
	            .uri("http://localhost:8081/api/departments/{id}", deptId)
	            .header(HttpHeaders.AUTHORIZATION, authHeader)
	            .retrieve()
	            .body(DepartmentDTO.class);
	}

	@Override
	public List<EmployeeResponseDTO> getAllEmployeesWithDepartmentusingRestClient(String authHeader) {
		List<Employee> emp = emprepo.findAll();
			
		List<DepartmentDTO> dept = restclient.get()
	            .uri("http://localhost:8081/api/departments")
	            .header(HttpHeaders.AUTHORIZATION, authHeader)
	            .retrieve()
	            .body(new ParameterizedTypeReference<List<DepartmentDTO>>() {});
		Map<Integer, DepartmentDTO> map = new HashMap<>();
		for(DepartmentDTO d : dept)
		{
			map.put(d.getDepartmentid(), d);
		}
		List<EmployeeResponseDTO> result = new ArrayList<>();
		for(Employee e : emp)
		{
			EmployeeResponseDTO em = new EmployeeResponseDTO();
			em.setEmployeeName(e.getEmployeeName());
			em.setEmail(e.getEmail());
			em.setSalary(e.getSalary());
		
			em.setDeptDTO(map.get(e.getDepartmentId()));
			
			result.add(em);
		}
		
		
		return result;
	}
	
	
	
	
	@Autowired DepartmentFeignClient deptopenfeign;
	
	public DepartmentDTO getEmployeesWithDepartmentusingOpenFeign(Integer employeeId, String authHeader) {
	    
		Employee emp = emprepo.getReferenceById(employeeId);
		Integer deptid = emp.getDepartmentId();
		DepartmentDTO dept = deptopenfeign.getDepartmentById(deptid,  authHeader);
		
	    return dept;
	}

	//Rest template
	@Override
	public String getDeptNameByIdusingresttemplate(Integer id, String authHeader) {
		Employee emp = emprepo.findById(id)
		        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
		Integer deptid = emp.getDepartmentId();
		
		//create headers
		HttpHeaders headers = new HttpHeaders();
		headers.set("Authorization", authHeader);
		
		//create request entity
		HttpEntity<Void> entity = new HttpEntity<>(headers);
		
		ResponseEntity<DepartmentDTO> response = resttemplate.exchange("http://localhost:8081/api/departments/"+deptid, HttpMethod.GET, entity, DepartmentDTO.class);
				
		return response.getBody().getDepartmentName();
	}

	//RestCLient
	@Override
	public String getLocationById(Integer id, String authHeader) {
		Employee emp = emprepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee does not exits"));
		Integer deptid = emp.getDepartmentId();
		DepartmentDTO dept = restclient.get()
				.uri("http://localhost:8081/api/departments/"+deptid)
				.header(HttpHeaders.AUTHORIZATION,authHeader)
				.retrieve()
				.body(DepartmentDTO.class);
		return dept.getLocation();
	}

	@Override
	public List<String> getDeptNameByIdusingfeigh(Integer id, String authHeader) {
		Employee emp = emprepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee does not exits"));
		Integer deptid = emp.getDepartmentId();
		DepartmentDTO dept = deptopenfeign.getDepartmentById(deptid, authHeader);
		
		List<String> result = new ArrayList<String>();
		result.add(emp.getEmployeeName());
		result.add(dept.getDepartmentName());
		return result;
	}
	
	
	


}
