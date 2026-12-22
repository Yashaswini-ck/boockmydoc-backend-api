
package com.bookmydoc.repository;

import com.bookmydoc.entity.Appointment;
import com.bookmydoc.entity.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientId(Long patientId);

    boolean existsByDoctorIdAndAppointmentTimeAndStatus(
        Long doctorId,
        java.time.LocalDateTime appointmentTime,
        AppointmentStatus status
    );

}
