CREATE UNIQUE INDEX IF NOT EXISTS uq_active_doctor_slot
ON appointments (doctor_id, appointment_time)
WHERE status = 'BOOKED';