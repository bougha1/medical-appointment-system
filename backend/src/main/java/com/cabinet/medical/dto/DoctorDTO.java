package com.cabinet.medical.dto;

import com.cabinet.medical.entity.Specialty;

public record DoctorDTO(
        Long id,
        String name,
        Specialty specialty
) {}
