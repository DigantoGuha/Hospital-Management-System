package com.example.hospital_management_system.hospitalmanagementsystem.controller;

import com.example.hospital_management_system.hospitalmanagementsystem.entity.Appointment;
import com.example.hospital_management_system.hospitalmanagementsystem.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<Appointment> addAppointment(@RequestBody Appointment appointment) {
        Appointment savedAppointment = appointmentService.saveAppointment(appointment);
        return new ResponseEntity<>(savedAppointment, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        return new ResponseEntity<>(appointment, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        Appointment updatedAppointment = appointmentService.updateAppointment(id, appointment);
        return new ResponseEntity<>(updatedAppointment, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Filter appointments by doctorName and/or date
    @GetMapping("/filter")
    public ResponseEntity<List<Appointment>> filterAppointments(
            @RequestParam(required = false) String doctorName,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        if (doctorName != null && date != null) {
            return new ResponseEntity<>(appointmentService.getAppointmentsByDoctorAndDate(doctorName, date), HttpStatus.OK);
        } else if (doctorName != null) {
            return new ResponseEntity<>(appointmentService.getAppointmentsByDoctorName(doctorName), HttpStatus.OK);
        } else if (date != null) {
            return new ResponseEntity<>(appointmentService.getAppointmentsByDate(date), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(appointmentService.getAllAppointments(), HttpStatus.OK);
        }
    }
}
