package com.cabinet.medical.bootstrap;

import com.cabinet.medical.entity.Doctor;
import com.cabinet.medical.entity.TimeSlot;
import com.cabinet.medical.entity.SlotStatus;
import com.cabinet.medical.entity.Specialty;
import com.cabinet.medical.repository.DoctorRepository;
import com.cabinet.medical.repository.TimeSlotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadData(
            DoctorRepository doctorRepository,
            TimeSlotRepository timeSlotRepository
    ) {
        return args -> {

            // 🔹 Médecins
            Doctor drHouse = new Doctor();
            drHouse.setName("Dr House");
            drHouse.setSpecialty(Specialty.GENERAL_PRACTICE);
            drHouse.setActive(true);

            Doctor drWilson = new Doctor();
            drWilson.setName("Dr Wilson");
            drWilson.setSpecialty(Specialty.CARDIOLOGY);
            drWilson.setActive(true);
            
            Doctor drKine = new Doctor();
            drHouse.setName("Dr Kiné");
            drHouse.setSpecialty(Specialty.DERMATOLOGY);
            drHouse.setActive(true);
            
            Doctor drJinn = new Doctor();
            drHouse.setName("Dr Jinn");
            drHouse.setSpecialty(Specialty.GENERAL_PRACTICE);
            drHouse.setActive(true);

            doctorRepository.saveAll(List.of(drHouse, drWilson));

            // 🔹 Créneaux Dr House
            TimeSlot slot1 = createSlot(
                    drHouse,
                    LocalDateTime.now().plusDays(1),
                    30
            );

            TimeSlot slot2 = createSlot(
                    drHouse,
                    LocalDateTime.now().plusDays(2),
                    30
            );

            // Créneau passé (non réservable)
            TimeSlot pastSlot = createSlot(
                    drHouse,
                    LocalDateTime.now().minusDays(1),
                    30
            );

            // 🔹 Créneaux Dr Wilson
            TimeSlot slot3 = createSlot(
                    drWilson,
                    LocalDateTime.now().plusDays(1).withHour(10),
                    45
            );

            timeSlotRepository.saveAll(
                    List.of(slot1, slot2, pastSlot, slot3)
            );
        };
    }

    private TimeSlot createSlot(Doctor doctor,
                                LocalDateTime start,
                                int durationMinutes) {

        TimeSlot slot = new TimeSlot();
        slot.setDoctor(doctor);
        slot.setStartTime(start);
        slot.setEndTime(start.plusMinutes(durationMinutes));
        slot.setStatus(SlotStatus.AVAILABLE);
        return slot;
    }
}
