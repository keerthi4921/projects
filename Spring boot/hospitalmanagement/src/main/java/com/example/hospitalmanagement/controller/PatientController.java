package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.service.PatientService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Patient> addPatient(
            @Valid @RequestBody Patient patient) {

        return new ResponseEntity<>(
                service.addPatient(patient),
                HttpStatus.CREATED);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable int id) {
        return service.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(
            @PathVariable int id,
            @Valid @RequestBody Patient patient) {

        return service.updatePatient(id, patient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable int id) {

        service.deletePatient(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/doctor/{doctorName}")
    public List<Patient> getPatientsByDoctor(
            @PathVariable String doctorName) {

        return service.getPatientsByDoctor(doctorName);
    }

    @GetMapping("/disease/{disease}")
    public List<Patient> getPatientsByDisease(
            @PathVariable String disease) {

        return service.getPatientsByDisease(disease);
    }

    @GetMapping("/status/{status}")
    public List<Patient> getPatientsByStatus(
            @PathVariable String status) {

        return service.getPatientsByStatus(status);
    }

    @GetMapping("/age/above/{age}")
    public List<Patient> getPatientsAboveAge(
            @PathVariable int age) {

        return service.getPatientsAboveAge(age);
    }
}