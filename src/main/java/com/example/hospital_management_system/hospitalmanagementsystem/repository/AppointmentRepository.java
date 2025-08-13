package com.example.hospital_management_system.hospitalmanagementsystem.repository;

import com.example.hospital_management_system.hospitalmanagementsystem.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctorName(String doctorName);

    List<Appointment> findByDate(LocalDate date);

    // Add this method to fix the error
    List<Appointment> findByDoctorNameAndDate(String doctorName, LocalDate date);
}
