package com.example.EmployeeManagement.exception;

public class IdDoesNotPresentException extends RuntimeException{
	private String message = "id is not present";
	
	public IdDoesNotPresentException() {
		super();
	}
	
	public IdDoesNotPresentException(String message) {
		this.message = message;
	}
	
	public String getMessage() {
		return super.getMessage();
	}

}
