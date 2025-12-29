package com.cabinet.medical.controller;

import com.cabinet.medical.dto.DoctorDTO;
import com.cabinet.medical.dto.TimeSlotDTO;
import com.cabinet.medical.mapper.DoctorMapper;
import com.cabinet.medical.mapper.TimeSlotMapper;
import com.cabinet.medical.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "http://localhost:4200")
public class DoctorController {

    private final DoctorService doctorService;
    private final DoctorMapper doctorMapper;
    private final TimeSlotMapper timeSlotMapper;

    public DoctorController(DoctorService doctorService,
                            DoctorMapper doctorMapper,
                            TimeSlotMapper timeSlotMapper) {
        this.doctorService = doctorService;
        this.doctorMapper = doctorMapper;
        this.timeSlotMapper = timeSlotMapper;
    }

    @GetMapping
    public List<DoctorDTO> getDoctors() {
        return doctorMapper.toDtoList(
                doctorService.getActiveDoctors()
        );
    }

    @GetMapping("/{id}/slots")
    public List<TimeSlotDTO> getSlots(@PathVariable Long id) {
        return timeSlotMapper.toDtoList(
                doctorService.getAvailableSlots(id)
        );
    }
}
