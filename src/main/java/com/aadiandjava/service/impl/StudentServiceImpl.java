package com.aadiandjava.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.Student;
import com.aadiandjava.repository.StudentRepository;
import com.aadiandjava.service.StudentService;


@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public String saveStudent(Student student) {
		studentRepository.save(student);
		return "Student Details Inserted Successfully";
	}
}
