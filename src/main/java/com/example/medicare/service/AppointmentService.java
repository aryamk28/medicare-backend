package com.example.medicare.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.medicare.entity.Appointment;
import com.example.medicare.repository.AppointmentRepository;

@Service

public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    public Appointment bookAppointment(
            Appointment appointment) {

        appointment.setStatus("PENDING");

        return repo.save(appointment);
    }

    public List<Appointment> getAppointments() {

        return repo.findAll();
    }

    public Appointment approveAppointment(Long id) {

        Appointment appointment =
                repo.findById(id).orElse(null);

        if(appointment != null) {

            appointment.setStatus("APPROVED");

            return repo.save(appointment);
        }

        return null;
    }

    public void deleteAppointment(Long id) {

        repo.deleteById(id);
    }
}
