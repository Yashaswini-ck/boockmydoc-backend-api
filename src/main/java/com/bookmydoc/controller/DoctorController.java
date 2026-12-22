
package com.bookmydoc.controller;

import com.bookmydoc.entity.Doctor;
import com.bookmydoc.service.DoctorService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> getAllDoctors(
            @RequestParam(required = false) String specialty) {

        return doctorService.getAllDoctors(specialty);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {

        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Doctor not found"
            );
        }

        return doctor;
    }
}
