package com.example.hospital_management_system.hospitalmanagementsystem.service;

import com.example.hospital_management_system.hospitalmanagementsystem.entity.Appointment;
import com.example.hospital_management_system.hospitalmanagementsystem.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    // Save new appointment
    public Appointment saveAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // Get appointment by ID
    public Appointment getAppointmentById(Long id) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        return appointment.orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
    }

    // Update appointment details
    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        Appointment existingAppointment = getAppointmentById(id);

        // Update the patient entity reference
        existingAppointment.setPatient(updatedAppointment.getPatient());
        existingAppointment.setDoctorName(updatedAppointment.getDoctorName());
        existingAppointment.setDate(updatedAppointment.getDate());
        existingAppointment.setStatus(updatedAppointment.getStatus());

        return appointmentRepository.save(existingAppointment);
    }

    // Delete appointment by ID
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    // Filter by doctorName
    public List<Appointment> getAppointmentsByDoctorName(String doctorName) {
        return appointmentRepository.findByDoctorName(doctorName);
    }

    // Filter by date
    public List<Appointment> getAppointmentsByDate(LocalDate date) {
        return appointmentRepository.findByDate(date);
    }

    // Filter by doctorName and date
    public List<Appointment> getAppointmentsByDoctorAndDate(String doctorName, LocalDate date) {
        return appointmentRepository.findByDoctorNameAndDate(doctorName, date);
    }
}
