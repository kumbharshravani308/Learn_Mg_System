package com.SpringBoot.service;

import com.SpringBoot.controller.CourseController;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBoot.Entity.Course;
import com.SpringBoot.Entity.Enrollment;
import com.SpringBoot.Entity.Student;
import com.SpringBoot.Repo.EnrollmentRepository;
import com.SpringBoot.Repo.StudentRepository;
import com.SpringBoot.dto.EnrollmentRequestDTO;
import com.SpringBoot.exception.DuplicateEnrollmentException;
import com.SpringBoot.exception.ResourceNotFoundException;

@Service
public class EnrollmentService {

	
	@Autowired
	public EnrollmentRepository enrollmentRepository;
	
	@Autowired
	public ModelMapper modelMapper;
	
	@Autowired
	public StudentRepository studentRepo;
	
	@Autowired
	public CourseService courseService;
	

	
	public void enrollStudent(EnrollmentRequestDTO enrollmentRequestDTO) {
		
		Student student = studentRepo.findById(enrollmentRequestDTO.getStudentId()).orElseThrow(() ->
			        new ResourceNotFoundException(
			            "Student not found with ID: " + enrollmentRequestDTO.getStudentId()
			      ));

		Course course = courseService.getCourseById(enrollmentRequestDTO.getCourseId()).orElseThrow(() ->
			        new ResourceNotFoundException(
			            "Course not found with ID: " + enrollmentRequestDTO.getCourseId()
			        ));
		
		if (enrollmentRepository.existsByStudentIdAndCourseId(
		        enrollmentRequestDTO.getStudentId(),
		        enrollmentRequestDTO.getCourseId())) {

		    throw new DuplicateEnrollmentException(
		        "Student already enrolled in this course"
		    );
		}
		
	    Enrollment enrollment = new Enrollment();

	    enrollment.setStudent(student);
	    enrollment.setCourse(course);

	    enrollmentRepository.save(enrollment);
		
	}

	public  Optional<Enrollment> enrollStudentById(int id) {
		Optional<Enrollment> enrol=enrollmentRepository.findById(id);
		return enrol;
		
	}
	

}
