package com.studentApplication.exception;

public class StudentNotFoundException extends RuntimeException{
	
	public StudentNotFoundException(String message) {
		System.out.println("student not found exception class Executed");
		super(message);
	}
	

}
