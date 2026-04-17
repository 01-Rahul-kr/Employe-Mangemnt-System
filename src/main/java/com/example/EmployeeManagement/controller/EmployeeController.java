package com.example.EmployeeManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.EmployeeManagement.dto.ResponseStructure;
import com.example.EmployeeManagement.entity.Employee;
import com.example.EmployeeManagement.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	//Save
	@PostMapping("/post")
	public ResponseEntity<ResponseStructure<Employee>> saveEmployee(@RequestBody Employee employee){
		return employeeService.saveEmployee(employee);
	}
	
	//get
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Employee>> getEmployee(@PathVariable int id){
		return employeeService.getEmployeeById(id);
	}
	
	//update
	@PutMapping("/put/{id}")
	public ResponseEntity<ResponseStructure<Employee>> updateEmployee(@PathVariable int id, @RequestBody Employee employee){
		return employeeService.updateEmpolyee(id, employee);
	}
	
	//Delete
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<Employee>> deleteEmployee(@PathVariable int id){
		return employeeService.deleteEmployeeById(id);
	}
	
	

}
