package com.cabinet.medical.mapper;

import com.cabinet.medical.entity.TimeSlot;
import com.cabinet.medical.dto.TimeSlotDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TimeSlotMapper {

    TimeSlotDTO toDto(TimeSlot timeSlot);

    List<TimeSlotDTO> toDtoList(List<TimeSlot> slots);
}
