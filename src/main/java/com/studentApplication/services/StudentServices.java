package com.studentApplication.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.studentApplication.dto.ApiResponse;
import com.studentApplication.entity.Student;
import com.studentApplication.exception.StudentNotFoundException;
import com.studentApplication.repository.StudentRepository;

@Service
public class StudentServices {

	@Autowired
	private StudentRepository studRepo;
	
	public Student addStudent(Student student) {
		return studRepo.save(student);
	}
	public List<Student> getAllStudents() {
		return studRepo.findAll();
	}
	
	public String deleteStudent(Long id) {
		
		studRepo.findById(id)
				.orElseThrow(() -> new StudentNotFoundException("Student Not Found" +id));
		System.out.println("Entered services 1");
		studRepo.deleteById(id);
		System.out.println("Entered services 2");
        return "Student deleted successfully";
	}
	public String updateStudent(Long id, Student updatedStudent) {
		Student student = studRepo.findById(id)
		        .orElseThrow(() -> new StudentNotFoundException("Student not found" +id));

		student.setFullName(updatedStudent.getFullName());
		studRepo.save(student);
		return "Record has been updated";
	}
	public Student getStudentById(Long id) {
		
	    return studRepo.findById(id)
		        .orElseThrow(() -> new StudentNotFoundException("Student not found" +id));

	}
	
	
}
