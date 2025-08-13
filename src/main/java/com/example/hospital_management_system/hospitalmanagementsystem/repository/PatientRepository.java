package com.example.hospital_management_system.hospitalmanagementsystem.repository;

import com.example.hospital_management_system.hospitalmanagementsystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    // You can add custom query methods later if needed
}