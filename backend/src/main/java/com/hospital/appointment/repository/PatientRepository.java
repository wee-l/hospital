package com.hospital.appointment.repository;

import com.hospital.appointment.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByUserId(Long userId);
    Optional<Patient> findByUserIdAndIdCard(Long userId, String idCard);
    boolean existsByUserIdAndIdCard(Long userId, String idCard);
}
