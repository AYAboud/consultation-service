package com.example.consultation_service.dto;

import com.example.consultation_service.entity.ConsultationStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ConsultationDTO {

    private Long id;
    private LocalDate date;
    private LocalTime time;
    private ConsultationStatus status;

    private PatientDTO patient;
    private DoctorDTO doctor;
}
