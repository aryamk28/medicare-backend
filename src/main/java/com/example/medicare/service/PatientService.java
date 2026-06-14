package com.example.medicare.service;

import com.example.medicare.entity.Patient;
import com.example.medicare.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class PatientService {

    @Autowired
    private PatientRepository repo;

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public Patient savePatient(Patient patient) {

        patient.setRole("USER");

        return repo.save(patient);
    }
    public void deletePatient(Long id) {
        repo.deleteById(id);
    }
    public Patient login(String email, String password) {

        return repo.findByEmailAndPassword(
                email,
                password
        );
    }
}