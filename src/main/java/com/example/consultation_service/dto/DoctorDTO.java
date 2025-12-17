package com.example.consultation_service.dto;

import lombok.Data;

@Data
public class DoctorDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String speciality;
    private String phone;
    private String email;
}
