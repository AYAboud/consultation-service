package com.example.consultation_service.repository;

import com.example.consultation_service.entity.Consultation;
import com.example.consultation_service.entity.ConsultationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    List<Consultation> findByDoctorId(Long doctorId);

    List<Consultation> findByPatientId(Long patientId);

    long countByDoctorId(Long doctorId);

    long countByDoctorIdAndStatus(Long doctorId, ConsultationStatus status);

    @Query("SELECT COUNT(DISTINCT c.patientId) FROM Consultation c WHERE c.doctorId = :doctorId")
    long countDistinctPatients(@Param("doctorId") Long doctorId);

    @Query("SELECT EXTRACT(DAY FROM c.date), COUNT(c) FROM Consultation c WHERE c.doctorId = :doctorId GROUP BY EXTRACT(DAY FROM c.date) ORDER BY EXTRACT(DAY FROM c.date)")
    List<Object[]> consultationsPerDay(@Param("doctorId") Long doctorId);

}
