package com.example.medicare.repository;

import com.example.medicare.entity.Patient;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {

    Patient findByEmailAndPassword(
            String email,
            String password
    );
}