package com.example.studentmanagement.service;

import com.example.studentmanagement.dao.StudentDAO;
import com.example.studentmanagement.Entity.Student;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public Student addStudent(Student student) {
        if (dao.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        return dao.save(student);
    }

    public List<Student> getAllStudents() {
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student updateStudent(int id, Student student) {
        Student existing = getStudentById(id);

        if (!existing.getEmail().equals(student.getEmail())
                && dao.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        existing.setStudentName(student.getStudentName());
        existing.setEmail(student.getEmail());
        existing.setPhoneNumber(student.getPhoneNumber());
        existing.setDepartment(student.getDepartment());
        existing.setYear(student.getYear());
        existing.setAdmissionDate(student.getAdmissionDate());
        existing.setFeeStatus(student.getFeeStatus());

        return dao.save(existing);
    }

    public String deleteStudent(int id) {
        getStudentById(id);
        dao.deleteById(id);
        return "Student deleted successfully";
    }

    public List<Student> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<Student> getByFeeStatus(String status) {
        return dao.findByFeeStatus(status);
    }
}