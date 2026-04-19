package com.aadiandjava.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aadiandjava.entity.Student;
import com.aadiandjava.service.StudentService;


@RestController
@RequestMapping("/student")
public class StudentRestController {
	
	@Autowired
	private StudentService service;
	
	@PostMapping("/insert")
	public ResponseEntity<String> saveStudent(@RequestBody Student student) {
		String msg = service.saveStudent(student);
		return new ResponseEntity<String>(msg, HttpStatus.CREATED);
	}
}
