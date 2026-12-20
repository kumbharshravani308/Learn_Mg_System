package com.SpringBoot.Repo;

import org.springframework.data.repository.CrudRepository;

import com.SpringBoot.Entity.Student;

public interface StudentRepository extends CrudRepository<Student, Long> {

}
