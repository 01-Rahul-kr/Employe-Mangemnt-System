package com.example.EmployeeManagement.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.EmployeeManagement.entity.Employee;
import com.example.EmployeeManagement.repository.EmployeeRepository;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepository employeeRepository;
	
	//for Inserting the data
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}
	
	//Getting data by EmployeeId
	public Employee getEmployeeById(int id) {
		Optional<Employee> optional = employeeRepository.findById(id);
		if(optional.isPresent()) {
			return optional.get();
		}else {
			return null;
		}
	}
	
	//Update employee
	public Employee updateEmployee(int id, Employee employee) {
		Optional<Employee> optional = employeeRepository.findById(id);
		if(optional.isPresent()) {
			employee.setId(id);
			return employeeRepository.save(employee);
		}else {
			return null;
		}
	}
	
	//Delete employee
	public Employee deleteEmployee(int id) {
		Optional<Employee> optional = employeeRepository.findById(id);
		if(optional.isPresent()) {
			Employee employee = optional.get();
			employeeRepository.delete(employee);
			return employee;
		}else {
			return null;
		}
	}

}
