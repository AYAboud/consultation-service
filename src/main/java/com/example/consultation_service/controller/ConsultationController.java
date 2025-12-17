package com.example.consultation_service.controller;

import com.example.consultation_service.dto.ConsultationDTO;
import com.example.consultation_service.entity.ConsultationStatus;
import com.example.consultation_service.service.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/consultations")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ConsultationController {

    private final ConsultationService consultationService;

    // ------------------------------------------------------------------
    // EXISTANT (NE PAS MODIFIER)
    // ------------------------------------------------------------------

    @GetMapping("/doctor/{doctorId}")
    public List<ConsultationDTO> getByDoctor(@PathVariable Long doctorId) {
        return consultationService.getByDoctor(doctorId);
    }

    // ------------------------------------------------------------------
    // NOUVELLES FONCTIONNALITÉS (STATISTIQUES)
    // ------------------------------------------------------------------

    // ✅ Total des consultations d’un docteur
    @GetMapping("/doctor/{doctorId}/count")
    public long countConsultations(@PathVariable Long doctorId) {
        return consultationService.countConsultations(doctorId);
    }

    // ✅ Nombre de consultations par statut (PLANNED, DONE, CANCELED)
    @GetMapping("/doctor/{doctorId}/count/status/{status}")
    public long countByStatus(
            @PathVariable Long doctorId,
            @PathVariable String status) {
        ConsultationStatus consultationStatus = ConsultationStatus.valueOf(status.toUpperCase());
        return consultationService.countByStatus(doctorId, consultationStatus);
    }
    // ✅ Nouveau endpoint pour les stats par jour
    @GetMapping("/doctor/{doctorId}/stats/days")
    public Map<Integer, Long> consultationsPerDay(@PathVariable Long doctorId) {
        return consultationService.consultationsPerDay(doctorId);
    }



    // ✅ Nombre de patients distincts suivis par le docteur
    @GetMapping("/doctor/{doctorId}/patients/count")
    public long countDistinctPatients(@PathVariable Long doctorId) {
        return consultationService.countDistinctPatients(doctorId);
    }
}
