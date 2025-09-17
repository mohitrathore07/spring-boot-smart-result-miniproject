package com.example.__smartresult_mini_project.repository;

import com.example.__smartresult_mini_project.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {

    Student findByRollNumber(String rollNumber);
}
