package com.SpringBoot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.Entity.Enrollment;
import com.SpringBoot.dto.EnrollmentRequestDTO;
import com.SpringBoot.service.EnrollmentService;


@RestController
public class EnrollmentController {

	@Autowired
	public EnrollmentService enrollmentService;
	
	
	@PostMapping("/enrollStudent")
	public void enrollStudent(@RequestBody EnrollmentRequestDTO enrollmentRequestDTO) {
		
		enrollmentService.enrollStudent(enrollmentRequestDTO);
	}
	
	
	@GetMapping("/enrollStudentById/{id}")
	public void getEnrollStudentById(@PathVariable ("id")int id) {
		enrollmentService.enrollStudentById(id);
		
	}
	
}
