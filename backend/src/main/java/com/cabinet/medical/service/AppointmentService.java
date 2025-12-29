package com.cabinet.medical.service;

import com.cabinet.medical.entity.Appointment;
import com.cabinet.medical.entity.TimeSlot;
import com.cabinet.medical.exception.SlotNotFoundException;
import com.cabinet.medical.repository.AppointmentRepository;
import com.cabinet.medical.repository.TimeSlotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class AppointmentService {

    private final TimeSlotRepository timeSlotRepository;
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(TimeSlotRepository timeSlotRepository,
                              AppointmentRepository appointmentRepository) {
        this.timeSlotRepository = timeSlotRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment book(Long slotId, String patientName) {

        TimeSlot slot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new SlotNotFoundException(slotId));

        slot.book(); // logique métier protégée

        Appointment appointment = new Appointment();
        appointment.setPatientName(patientName);
        appointment.setTimeSlot(slot);
        appointment.setCreatedAt(LocalDateTime.now());

        return appointmentRepository.save(appointment);
    }
}
