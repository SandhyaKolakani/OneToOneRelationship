package com.spring.rest.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.rest.model.Student;
import com.spring.rest.service.StudentService;

@RestController
@RequestMapping("/api/v1/students")

public class StudentController {

	@Autowired
	public StudentService studentService;
	
	@PostMapping("/saveStudent")
	public ResponseEntity<Student> saveStudent(@RequestBody Student student){
		 Student savedStudent =  studentService.saveStudent(student);
		 
		 return ResponseEntity.status(HttpStatus.CREATED)
				 			  .header("Info", "Student Data Saved Successfully...")
				 			  .body(savedStudent);
	}
	
	@GetMapping("/allStudents")
	public ResponseEntity<List<Student>> getAllStudents() {
	    List<Student> students = studentService.getAllStudents();
	    return ResponseEntity.ok(students);
	}
	
	
}
