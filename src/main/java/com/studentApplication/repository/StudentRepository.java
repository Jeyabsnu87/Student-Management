package com.studentApplication.repository;



import org.springframework.stereotype.Repository;

import com.studentApplication.entity.Student;

@Repository
public interface StudentRepository extends org.springframework.data.jpa.repository.JpaRepository<Student, Long>{
	

}
