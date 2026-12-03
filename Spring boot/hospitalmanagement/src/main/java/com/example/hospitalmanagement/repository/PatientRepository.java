package com.example.hospitalmanagement.repository;

import com.example.hospitalmanagement.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

    List<Patient> findByDoctorNameContainingIgnoreCase(String doctorName);

    List<Patient> findByDiseaseContainingIgnoreCase(String disease);

    List<Patient> findByPatientStatusIgnoreCase(String status);

    List<Patient> findByAgeGreaterThan(Integer age);
}