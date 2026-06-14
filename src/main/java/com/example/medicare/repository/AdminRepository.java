package com.example.medicare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.medicare.entity.Admin;

public interface AdminRepository
extends JpaRepository<Admin, Long>{

    Admin findByUsername(String username);

}
