package com.example.consultation_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "consultations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long doctorId;   // référence vers doctor-service
    private Long patientId;  // référence vers patient-service

    private LocalDate date;
    private LocalTime time;

    @Enumerated(EnumType.STRING)
    private ConsultationStatus status;
}
