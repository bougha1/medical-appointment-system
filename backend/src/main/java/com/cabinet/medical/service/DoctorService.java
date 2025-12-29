package com.cabinet.medical.service;

import com.cabinet.medical.entity.Doctor;
import com.cabinet.medical.entity.TimeSlot;
import com.cabinet.medical.entity.SlotStatus;
import com.cabinet.medical.exception.DoctorNotFoundException;
import com.cabinet.medical.repository.DoctorRepository;
import com.cabinet.medical.repository.TimeSlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final TimeSlotRepository timeSlotRepository;

    public DoctorService(DoctorRepository doctorRepository,
                         TimeSlotRepository timeSlotRepository) {
        this.doctorRepository = doctorRepository;
        this.timeSlotRepository = timeSlotRepository;
    }

    public List<Doctor> getActiveDoctors() {
        return doctorRepository.findByActiveTrue();
    }

    public List<TimeSlot> getAvailableSlots(Long doctorId) {
        doctorRepository.findById(doctorId)
            .orElseThrow(() -> new DoctorNotFoundException(doctorId));

        return timeSlotRepository.findByDoctorIdAndStatusAndStartTimeAfter(
                doctorId,
                SlotStatus.AVAILABLE,
                LocalDateTime.now()
        );
    }
}
