package com.hospital.hospitalappointment;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private AppointmentRepository appointmentRepository;

    public AppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @PostMapping("/book")
    public Appointment addAppointment(@RequestBody Appointment appointment) {

        if (appointmentRepository.existsByDoctorIdAndDateAndTime(
                appointment.getDoctorId(),
                appointment.getDate(),
                appointment.getTime())) {

            throw new RuntimeException("Appointment already booked!");
        }

        return appointmentRepository.save(appointment);
    }
    @GetMapping("/all")
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }
}