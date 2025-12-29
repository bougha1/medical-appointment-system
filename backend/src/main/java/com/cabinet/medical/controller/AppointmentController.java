package com.cabinet.medical.controller;

import com.cabinet.medical.dto.AppointmentDTO;
import com.cabinet.medical.dto.AppointmentRequestDTO;
import com.cabinet.medical.mapper.AppointmentMapper;
import com.cabinet.medical.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:4200")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final AppointmentMapper appointmentMapper;

    public AppointmentController(AppointmentService appointmentService,
                                 AppointmentMapper appointmentMapper) {
        this.appointmentService = appointmentService;
        this.appointmentMapper = appointmentMapper;
    }

    @PostMapping
    public AppointmentDTO book(@RequestBody @Valid AppointmentRequestDTO request) {
        return appointmentMapper.toDto(
                appointmentService.book(
                        request.slotId(),
                        request.patientName()
                )
        );
    }
}
