package com.example.studentmanagement.repository;

import com.example.studentmanagement.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    boolean existsByEmail(String email);

    List<Student> findByDepartment(String department);

    List<Student> findByFeeStatus(String feeStatus);
}