package com.example.medicare.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.medicare.entity.Doctor;
import com.example.medicare.service.DoctorService;

@RestController

@RequestMapping("/api/doctors")

@CrossOrigin(origins = "*")

public class DoctorController {

    @Autowired
    private DoctorService service;

    @PostMapping

    public Doctor addDoctor(
            @RequestBody Doctor doctor) {

        return service.addDoctor(doctor);
    }
    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id) {

        service.deleteDoctor(id);

    }
    @PutMapping("/{id}/availability")
    public Doctor updateAvailability(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {

        return service.updateAvailability(
                id,
                doctor.getAvailability()
        );
    }

    @GetMapping

    public List<Doctor> getDoctors() {

        return service.getAllDoctors();
    }
}
