package com.example.consultation_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class PatientDTO {

    private Long id;

    private String firstName;
    private String lastName;

    private Integer age;
    private String phone;
    private String email;

    private String maladie;

    private Integer severity;
    private Integer durationDays;
    private Integer hospitalizationsLastYear;
    private Integer functionalScore;
    private Double bmi;

    private String symptomsDescription;
    private List<String> symptoms;
}
