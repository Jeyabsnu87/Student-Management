package com.studentApplication.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;

@Entity
@Table(name= "Students")
public class Student {
	
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int rollNo;

@Column(nullable = false)
@NotBlank(message = "Full Name is required")
private String fullName;

@Column(nullable = false)
private String department;

public int getRollNo() {
	return rollNo;
}

public void setRollNo(int rollNo) {
	this.rollNo = rollNo;
}

public String getFullName() {
	return fullName;
}

public void setFullName(String fullName) {
	this.fullName = fullName;
}

public String getDepartment() {
	return department;
}

public void setDepartment(String department) {
	this.department = department;
}



}

