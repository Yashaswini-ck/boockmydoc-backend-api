
package com.bookmydoc;

import com.bookmydoc.entity.Doctor;
import com.bookmydoc.entity.Patient;
import com.bookmydoc.repository.DoctorRepository;
import com.bookmydoc.repository.PatientRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDatabase(
            DoctorRepository doctorRepository,
            PatientRepository patientRepository) {

        return args -> {

            if (doctorRepository.count() == 0) {

                doctorRepository.save(new Doctor(
                        "Dr. Ananya Reddy", "Cardiology", 800.0, 12));

                doctorRepository.save(new Doctor(
                        "Dr. Rahul Verma", "Dermatology", 600.0, 8));

                doctorRepository.save(new Doctor(
                        "Dr. Meera Iyer", "Pediatrics", 500.0, 15));

                doctorRepository.save(new Doctor(
                        "Dr. Suresh Kumar", "Orthopedics", 900.0, 20));

                doctorRepository.save(new Doctor(
                        "Dr. Farah Khan", "Cardiology", 1000.0, 18));
            }

            if (patientRepository.count() == 0) {

                patientRepository.save(new Patient(
                        "Arun Kumar", "9876543210", "arun@example.com"));

                patientRepository.save(new Patient(
                        "Priya Sharma", "9876543211", "priya@example.com"));

                patientRepository.save(new Patient(
                        "Rahul Reddy", "9876543212", "rahul@example.com"));
            }
        };
    }
}
