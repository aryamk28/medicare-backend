package com.example.medicare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.medicare.entity.Appointment;

public interface AppointmentRepository
extends JpaRepository<Appointment, Long>{

	List<Appointment> findByPatientName(String patientName);

}
