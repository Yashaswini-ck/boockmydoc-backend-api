
package com.bookmydoc.controller;

import com.bookmydoc.dto.AppointmentResponse;
import com.bookmydoc.dto.BookAppointmentRequest;
import com.bookmydoc.entity.Appointment;
import com.bookmydoc.service.AppointmentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Book a new appointment
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponse bookAppointment(
            @Valid @RequestBody BookAppointmentRequest request) {

        Appointment appointment = appointmentService.bookAppointment(
                request.getDoctorId(),
                request.getPatientId(),
                request.getAppointmentTime()
        );

        return new AppointmentResponse(appointment);
    }

    // Get appointments for a patient
    @GetMapping
    public List<AppointmentResponse> getAppointments(
            @RequestParam Long patientId) {

        return appointmentService.getAppointmentsByPatient(patientId)
                .stream()
                .map(AppointmentResponse::new)
                .toList();
    }

    // Cancel an appointment
    @DeleteMapping("/{id}")
    public AppointmentResponse cancelAppointment(@PathVariable Long id) {

        Appointment appointment =
                appointmentService.cancelAppointment(id);

        return new AppointmentResponse(appointment);
    }
}
