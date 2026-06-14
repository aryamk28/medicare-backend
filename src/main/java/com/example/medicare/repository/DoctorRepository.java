package com.example.medicare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.medicare.entity.Doctor;


public interface DoctorRepository
extends JpaRepository<Doctor, Long>{

}