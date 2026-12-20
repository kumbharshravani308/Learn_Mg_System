package com.SpringBoot.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.Entity.Course;
import com.SpringBoot.dto.CourseRequestDTO;
import com.SpringBoot.service.CourseService;

import jakarta.validation.Valid;

@RestController
public class CourseController {

	@Autowired
	public CourseService courseService;
	
	@PostMapping("/registerCourse")
	public void registerCourse(@Valid @RequestBody CourseRequestDTO courseRequestDTO) {
		
		courseService.addCourse(courseRequestDTO);
		
	}
	
	@GetMapping("/getAllCourses")
	public Iterable<Course> getAllCourse(@RequestParam int page
			,@RequestParam(required = false) String search){
		Iterable<Course> courses=courseService.getAllCourses(page,search);
		return courses;
	}
	
	@GetMapping("getById/{id}")
	public Optional<Course> getCourseById(@PathVariable("id") long id) {
		return courseService.getCourseById(id);
	}
}
