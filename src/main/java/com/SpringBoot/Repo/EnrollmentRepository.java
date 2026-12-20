package com.SpringBoot.Repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.SpringBoot.Entity.Enrollment;

@Repository
public interface EnrollmentRepository  extends CrudRepository<Enrollment, Integer>{

	boolean existsById(Long studentId, Long studentId2);

	boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
	
}
