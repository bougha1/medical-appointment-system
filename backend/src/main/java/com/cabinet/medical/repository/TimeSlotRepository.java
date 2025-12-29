package com.cabinet.medical.repository;

import com.cabinet.medical.entity.TimeSlot;
import com.cabinet.medical.entity.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByDoctorIdAndStatusAndStartTimeAfter(
            Long doctorId,
            SlotStatus status,
            LocalDateTime dateTime
    );
}
