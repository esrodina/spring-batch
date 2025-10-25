package com.example.spring_batch.spring_batch.repository;

import com.example.spring_batch.spring_batch.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {


}
