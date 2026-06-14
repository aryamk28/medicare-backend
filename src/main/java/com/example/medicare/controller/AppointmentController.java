package com.example.medicare.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.medicare.entity.Appointment;
import com.example.medicare.service.AppointmentService;

@RestController

@RequestMapping("/api/appointments")

@CrossOrigin(origins = "*")

public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping

    public Appointment bookAppointment(
            @RequestBody Appointment appointment) {

        return service.bookAppointment(appointment);
    }

    @GetMapping

    public List<Appointment> getAppointments() {

        return service.getAppointments();
    }

    @PutMapping("/{id}")

    public Appointment approveAppointment(
            @PathVariable Long id) {

        return service.approveAppointment(id);
    }

    @DeleteMapping("/{id}")

    public void deleteAppointment(
            @PathVariable Long id) {

        service.deleteAppointment(id);
    }
}