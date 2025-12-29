package com.cabinet.medical.dto;

import java.time.LocalDateTime;

public record AppointmentDTO(
        Long id,
        String patientName,
        Long timeSlotId,
        LocalDateTime createdAt
) {}
