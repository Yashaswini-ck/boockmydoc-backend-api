
package com.bookmydoc.service;

import com.bookmydoc.entity.Appointment;
import com.bookmydoc.entity.AppointmentStatus;
import com.bookmydoc.entity.Doctor;
import com.bookmydoc.entity.Patient;
import com.bookmydoc.repository.AppointmentRepository;
import com.bookmydoc.repository.DoctorRepository;
import com.bookmydoc.repository.PatientRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    @Test
    void shouldBookAppointmentSuccessfully() {
        Doctor doctor = new Doctor();
        Patient patient = new Patient();
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);

        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));
        when(appointmentRepository.existsByDoctorIdAndAppointmentTimeAndStatus(
                1L, futureTime, AppointmentStatus.BOOKED)).thenReturn(false);

        when(appointmentRepository.save(any(Appointment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Appointment result = appointmentService.bookAppointment(
                1L, 1L, futureTime);

        assertNotNull(result);
        assertEquals(AppointmentStatus.BOOKED, result.getStatus());
        verify(appointmentRepository).save(any(Appointment.class));
    }

    @Test
    void shouldRejectDoubleBooking() {
        Doctor doctor = new Doctor();
        Patient patient = new Patient();
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);

        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));
        when(patientRepository.findById(2L)).thenReturn(Optional.of(patient));
        when(appointmentRepository.existsByDoctorIdAndAppointmentTimeAndStatus(
                1L, futureTime, AppointmentStatus.BOOKED)).thenReturn(true);

        assertThrows(IllegalStateException.class, () ->
                appointmentService.bookAppointment(1L, 2L, futureTime));

        verify(appointmentRepository, never()).save(any(Appointment.class));
    }

    @Test
    void shouldRejectPastAppointment() {
        LocalDateTime pastTime = LocalDateTime.now().minusDays(1);

        assertThrows(IllegalArgumentException.class, () ->
                appointmentService.bookAppointment(1L, 1L, pastTime));

        verify(appointmentRepository, never()).save(any(Appointment.class));
    }
}
