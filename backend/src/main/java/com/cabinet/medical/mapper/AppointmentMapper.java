package com.cabinet.medical.mapper;

import com.cabinet.medical.entity.Appointment;
import com.cabinet.medical.dto.AppointmentDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

	@Mapping(
			  target = "timeSlotId",
			  expression = "java(appointment.getTimeSlot().getId())"
			)
			AppointmentDTO toDto(Appointment appointment);
}
