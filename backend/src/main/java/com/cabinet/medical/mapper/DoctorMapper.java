package com.cabinet.medical.mapper;

import com.cabinet.medical.entity.Doctor;
import com.cabinet.medical.dto.DoctorDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    DoctorDTO toDto(Doctor doctor);

    List<DoctorDTO> toDtoList(List<Doctor> doctors);
}
