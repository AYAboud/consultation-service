package com.example.consultation_service.service;

import com.example.consultation_service.client.DoctorClient;
import com.example.consultation_service.client.PatientClient;
import com.example.consultation_service.dto.ConsultationDTO;
import com.example.consultation_service.dto.DoctorDTO;
import com.example.consultation_service.dto.PatientDTO;
import com.example.consultation_service.entity.Consultation;
import com.example.consultation_service.entity.ConsultationStatus;
import com.example.consultation_service.repository.ConsultationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;

    // ------------------------------------------------------------------
    // EXISTANT (INCHANGÉ)
    // ------------------------------------------------------------------
    public List<ConsultationDTO> getByDoctor(Long doctorId) {
        return consultationRepository.findByDoctorId(doctorId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // ------------------------------------------------------------------
    // NOUVELLES FONCTIONNALITÉS (STATISTIQUES)
    // ------------------------------------------------------------------

    /** 🔹 Total consultations d’un docteur */
    public long countConsultations(Long doctorId) {
        return consultationRepository.countByDoctorId(doctorId);
    }

    /** 🔹 Consultations par statut */
    public long countByStatus(Long doctorId, ConsultationStatus status) {
        return consultationRepository.countByDoctorIdAndStatus(doctorId, status);
    }

    /** 🔹 Nombre de patients distincts */
    public long countDistinctPatients(Long doctorId) {
        return consultationRepository.countDistinctPatients(doctorId);
    }

    /** 🔹 Consultations par jour (pour charts) */
    public Map<Integer, Long> consultationsPerDay(Long doctorId) {
        List<Object[]> rows =
                consultationRepository.consultationsPerDay(doctorId);

        Map<Integer, Long> stats = new LinkedHashMap<>();
        for (Object[] row : rows) {
            Integer day = ((Number) row[0]).intValue();
            Long count = ((Number) row[1]).longValue();
            stats.put(day, count);
        }
        return stats;
    }

    // ------------------------------------------------------------------
    // MAPPING (LOGIQUE INCHANGÉE)
    // ------------------------------------------------------------------
    private ConsultationDTO mapToDTO(Consultation consultation) {

        PatientDTO patient = null;
        DoctorDTO doctor = null;

        try {
            patient = patientClient.getPatientById(
                    consultation.getPatientId()
            );
        } catch (Exception e) {
            log.warn(
                    "Patient service unavailable for id {}",
                    consultation.getPatientId()
            );
        }

        try {
            doctor = doctorClient.getDoctorById(
                    consultation.getDoctorId()
            );
        } catch (Exception e) {
            log.warn(
                    "Doctor service unavailable for id {}",
                    consultation.getDoctorId()
            );
        }

        ConsultationDTO dto = new ConsultationDTO();
        dto.setId(consultation.getId());
        dto.setDate(consultation.getDate());
        dto.setTime(consultation.getTime());
        dto.setStatus(consultation.getStatus());
        dto.setPatient(patient); // nullable OK
        dto.setDoctor(doctor);   // nullable OK

        return dto;
    }
}
