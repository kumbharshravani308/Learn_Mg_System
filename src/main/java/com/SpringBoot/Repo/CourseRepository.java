package com.SpringBoot.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.SpringBoot.Entity.Course;

@Repository
public interface CourseRepository extends  CrudRepository<Course, Long>,PagingAndSortingRepository<Course, Long> {
	 
}
