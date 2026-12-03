package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.repository.PatientRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient addPatient(Patient patient) {
        return repository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Patient getPatientById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient not found"));
    }

    public Patient updatePatient(int id, Patient patient) {

        Patient existing = getPatientById(id);

        existing.setPatientName(patient.getPatientName());
        existing.setAge(patient.getAge());
        existing.setGender(patient.getGender());
        existing.setPhoneNumber(patient.getPhoneNumber());
        existing.setDisease(patient.getDisease());
        existing.setDoctorName(patient.getDoctorName());
        existing.setAdmissionDate(patient.getAdmissionDate());
        existing.setRoomNumber(patient.getRoomNumber());
        existing.setPatientStatus(patient.getPatientStatus());

        return repository.save(existing);
    }

    public void deletePatient(int id) {
        getPatientById(id);
        repository.deleteById(id);
    }

    public List<Patient> getPatientsByDoctor(String doctorName) {
        return repository.findByDoctorNameContainingIgnoreCase(doctorName);
    }

    public List<Patient> getPatientsByDisease(String disease) {
        return repository.findByDiseaseContainingIgnoreCase(disease);
    }

    public List<Patient> getPatientsByStatus(String status) {
        return repository.findByPatientStatusIgnoreCase(status);
    }

    public List<Patient> getPatientsAboveAge(int age) {
        return repository.findByAgeGreaterThan(age);
    }
}