
package com.bookmydoc.service;

import com.bookmydoc.entity.Doctor;
import com.bookmydoc.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors(String specialty) {

        if (specialty != null && !specialty.isBlank()) {
            return doctorRepository.findBySpecialtyIgnoreCase(specialty);
        }

        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }
}
