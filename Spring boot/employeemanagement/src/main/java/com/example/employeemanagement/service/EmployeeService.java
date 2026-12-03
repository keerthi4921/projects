package com.example.employeemanagement.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee addEmployee(Employee employee) {

        if (repository.existsByEmail(employee.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        return repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(int id) {

        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Employee not found"));
    }

    public Employee updateEmployee(int id, Employee employee) {

        Employee existing = getEmployeeById(id);

        if (repository.existsByEmailAndIdNot(employee.getEmail(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already exists");
        }

        existing.setEmployeeName(employee.getEmployeeName());
        existing.setEmail(employee.getEmail());
        existing.setPhoneNumber(employee.getPhoneNumber());
        existing.setDesignation(employee.getDesignation());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());
        existing.setJoiningDate(employee.getJoiningDate());
        existing.setEmploymentStatus(employee.getEmploymentStatus());

        return repository.save(existing);
    }

    public void deleteEmployee(int id) {
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }

    public List<Employee> getByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<Employee> getByDesignation(String designation) {
        return repository.findByDesignationIgnoreCase(designation);
    }

    public List<Employee> getBySalary(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }
}