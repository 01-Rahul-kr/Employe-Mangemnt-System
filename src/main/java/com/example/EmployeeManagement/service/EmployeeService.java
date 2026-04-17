package com.example.EmployeeManagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.EmployeeManagement.dao.EmployeeDao;
import com.example.EmployeeManagement.dto.ResponseStructure;
import com.example.EmployeeManagement.entity.Employee;
import com.example.EmployeeManagement.exception.IdDoesNotPresentException;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeDao employeeDao;
	
	//Save
	public ResponseEntity<ResponseStructure<Employee>> saveEmployee(Employee employee){
		
		Employee receivedEmployee = employeeDao.saveEmployee(employee);
		ResponseStructure<Employee> responseStructure = new ResponseStructure<Employee>();
		
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Success");
		responseStructure.setData(receivedEmployee);
		return new ResponseEntity<ResponseStructure<Employee>>(responseStructure, HttpStatus.CREATED);
	}
	
	//Get
	public ResponseEntity<ResponseStructure<Employee>> getEmployeeById(int id){
		
		Employee employee = employeeDao.getEmployeeById(id);
		if(employee != null) {
			ResponseStructure<Employee> responseStructure = new ResponseStructure<Employee>();
			responseStructure.setStatuscode(HttpStatus.CREATED.value());
			responseStructure.setMessage("Success");
			responseStructure.setData(employee);
			return new ResponseEntity<ResponseStructure<Employee>>(responseStructure, HttpStatus.OK);
		}else {
			throw new IdDoesNotPresentException("id"+ id+ ", not present in DB");
		}
		
	}
	
	//delete 
	public ResponseEntity<ResponseStructure<Employee>> deleteEmployeeById(int id){

	    Employee deleteEmployee = employeeDao.deleteEmployee(id);

	    if(deleteEmployee != null) {

	        ResponseStructure<Employee> responseStructure = new ResponseStructure<Employee>();
	        responseStructure.setStatuscode(HttpStatus.OK.value());
	        responseStructure.setMessage("Employee deleted Successfully");
	        responseStructure.setData(deleteEmployee);

	        return new ResponseEntity<ResponseStructure<Employee>>(responseStructure, HttpStatus.OK);

	    } else {
	        throw new IdDoesNotPresentException("id " + id + ", data not found");
	    }
	}
    //Update 
    public ResponseEntity<ResponseStructure<Employee>> updateEmpolyee(int id, Employee empolyee){
    		Employee updateEmployee = employeeDao.updateEmployee(id, empolyee);
    		
    		if(updateEmployee != null) {
    			ResponseStructure<Employee> responseStructure = new ResponseStructure<Employee>();
    			responseStructure.setStatuscode(HttpStatus.OK.value());
    			responseStructure.setMessage("Employee updated successfully");
    			responseStructure.setData(updateEmployee);
    			return new ResponseEntity<ResponseStructure<Employee>>(responseStructure, HttpStatus.OK);
    		}else {
    			throw new IdDoesNotPresentException("id :" + id + ", not present in DB");
    		}
    }

}
