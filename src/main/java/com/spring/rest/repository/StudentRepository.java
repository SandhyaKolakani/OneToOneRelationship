package com.spring.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.rest.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
