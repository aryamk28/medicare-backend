package com.example.medicare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.medicare.entity.Doctor;
import com.example.medicare.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repo;

    public Doctor addDoctor(Doctor doctor) {
        return repo.save(doctor);
    }

    public void deleteDoctor(Long id) {
        repo.deleteById(id);
    }
    public Doctor updateAvailability(
            Long id,
            String availability) {

        Doctor doctor = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctor.setAvailability(availability);

        return repo.save(doctor);
    }
    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }
}