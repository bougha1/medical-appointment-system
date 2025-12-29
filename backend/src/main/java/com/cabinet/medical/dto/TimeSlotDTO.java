package com.cabinet.medical.dto;

import java.time.LocalDateTime;

public record TimeSlotDTO(
        Long id,
        LocalDateTime startTime,
        LocalDateTime endTime
) {}
