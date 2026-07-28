package com.studentApplication.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentApplication.dto.ApiResponse;
import com.studentApplication.entity.Student;
import com.studentApplication.services.StudentServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentServices services;
	
	@PostMapping("/add")
	public ResponseEntity<ApiResponse<Student>> addStudent(@Valid @RequestBody Student student) {
		Student addedstudent = services.addStudent(student); 	
		 return ResponseEntity.ok(
				    new ApiResponse<>(
				        true,
				        "Student Record Added",
				        addedstudent,
				        LocalDateTime.now()
				    )
				);
	}
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable Long id) {
		Student stuById =  services.getStudentById(id); 	
		return ResponseEntity.ok(
			    new ApiResponse<>(
			        true,
			        "Student Record Fetched",
			        stuById,
			        LocalDateTime.now()
			    )
			);
	}
	@GetMapping("/list")
	public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
		List<Student> listStu = services.getAllStudents(); 
		return ResponseEntity.ok(
			    new ApiResponse<>(
				        true,
				        "Student Records Listed",
				        listStu,
				        LocalDateTime.now()
				    )
				);
    }
	@PostMapping("/update/{id}")
	public ResponseEntity<ApiResponse<String>> updateStudent(@PathVariable Long id,@Valid @RequestBody Student student) {
		String updatedStu =  services.updateStudent(id, student); 
		return ResponseEntity.ok(
			    new ApiResponse<>(
			        true,
			        "Student Record Updated",
			        updatedStu,
			        LocalDateTime.now()
			    )
			);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ApiResponse<String>> deleteStudent(@PathVariable Long id) {
		String message = services.deleteStudent(id);
		return ResponseEntity.ok(
			    new ApiResponse<>(
				        true,
				        "Student Record Deleted",
				        message,
				        LocalDateTime.now()
				    )
				);
	}
}
