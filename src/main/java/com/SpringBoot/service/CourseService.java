package com.SpringBoot.service;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.jaxb.SpringDataJaxb.PageRequestDto;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.SpringBoot.Entity.Course;
import com.SpringBoot.Entity.Student;
import com.SpringBoot.Repo.CourseRepository;
import com.SpringBoot.dto.CourseRequestDTO;

import com.SpringBoot.exception.ResourceNotFoundException;

@Service
public class CourseService {

	@Autowired
	public CourseRepository courseRepository;
	
	@Autowired
	public ModelMapper modelMapper;
	
	public void addCourse(CourseRequestDTO courseRequestDTO) {
		
		
		Course course=modelMapper.map(courseRequestDTO, Course.class);
		courseRepository.save(course);
		
	}

	public Iterable<Course> getAllCourses(int page, String search) {

		Sort s=Sort.by("title").ascending();
		
     	PageRequest p=PageRequest.of(page, 5, s);
		return courseRepository.findAll(p);
	}

	public Optional<Course> getCourseById(long id) {
			
		 Optional<Course> course=courseRepository.findById(id);
		 return course;
	}

	

}
