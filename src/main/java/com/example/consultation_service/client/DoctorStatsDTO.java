package com.example.consultation_service.client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorStatsDTO {
    private long totalConsultations;
    private long planned;
    private long done;
    private long canceled;
    private long totalPatients;
}
