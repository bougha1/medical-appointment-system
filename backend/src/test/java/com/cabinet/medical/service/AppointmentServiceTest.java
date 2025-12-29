package com.cabinet.medical.service;

import com.cabinet.medical.entity.Appointment;
import com.cabinet.medical.entity.Doctor;
import com.cabinet.medical.entity.TimeSlot;
import com.cabinet.medical.entity.SlotStatus;
import com.cabinet.medical.entity.Specialty;
import com.cabinet.medical.exception.SlotNotBookableException;
import com.cabinet.medical.exception.SlotNotFoundException;
import com.cabinet.medical.repository.AppointmentRepository;
import com.cabinet.medical.repository.TimeSlotRepository;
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
    private TimeSlotRepository timeSlotRepository;

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AppointmentService appointmentService;
    
    //Réservation
    @Test
    void shouldBookAvailableFutureSlot() {
        // GIVEN
        TimeSlot slot = buildFutureAvailableSlot();

        when(timeSlotRepository.findById(1L))
                .thenReturn(Optional.of(slot));

        when(appointmentRepository.save(any(Appointment.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // WHEN
        Appointment appointment = appointmentService.book(1L, "John Doe");

        // THEN
        assertNotNull(appointment);
        assertEquals("John Doe", appointment.getPatientName());
        assertEquals(SlotStatus.BOOKED, slot.getStatus());

        verify(appointmentRepository).save(any(Appointment.class));
    }
    
    //Créneau réservé
    @Test
    void shouldThrowExceptionWhenSlotAlreadyBooked() {
        // GIVEN
        TimeSlot slot = buildFutureAvailableSlot();
        slot.book(); // déjà réservé

        when(timeSlotRepository.findById(1L))
                .thenReturn(Optional.of(slot));

        // THEN
        assertThrows(
                SlotNotBookableException.class,
                () -> appointmentService.book(1L, "John Doe")
        );

        verify(appointmentRepository, never()).save(any());
    }

    //Créneau passé
    @Test
    void shouldThrowExceptionWhenSlotIsInPast() {
        // GIVEN
        TimeSlot slot = buildPastSlot();

        when(timeSlotRepository.findById(1L))
                .thenReturn(Optional.of(slot));

        // THEN
        assertThrows(
                SlotNotBookableException.class,
                () -> appointmentService.book(1L, "John Doe")
        );
    }

    //Créneau inexistant
    @Test
    void shouldThrowExceptionWhenSlotNotFound() {
        when(timeSlotRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                SlotNotFoundException.class,
                () -> appointmentService.book(1L, "John Doe")
        );
    }

    private TimeSlot buildFutureAvailableSlot() {
        Doctor doctor = new Doctor();
        doctor.setId(1L);
        doctor.setName("Dr House");
        doctor.setSpecialty(Specialty.GENERAL_PRACTICE);

        TimeSlot slot = new TimeSlot();
        slot.setDoctor(doctor);
        slot.setStartTime(LocalDateTime.now().plusDays(1));
        slot.setEndTime(LocalDateTime.now().plusDays(1).plusMinutes(30));
        slot.setStatus(SlotStatus.AVAILABLE);

        return slot;
    }

    private TimeSlot buildPastSlot() {
        TimeSlot slot = buildFutureAvailableSlot();
        slot.setStartTime(LocalDateTime.now().minusDays(1));
        return slot;
    }
}

    
