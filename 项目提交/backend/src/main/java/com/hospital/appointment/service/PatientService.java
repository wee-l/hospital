package com.hospital.appointment.service;

import com.hospital.appointment.dto.PatientRequest;
import com.hospital.appointment.entity.Patient;
import com.hospital.appointment.exception.BusinessException;
import com.hospital.appointment.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public List<Patient> list(Long userId) {
        return patientRepository.findByUserId(userId);
    }

    @Transactional
    public Patient create(Long userId, PatientRequest req) {
        if (patientRepository.existsByUserIdAndIdCard(userId, req.getIdCard())) {
            throw new BusinessException("该就诊人已存在");
        }
        Patient p = new Patient();
        p.setUserId(userId);
        p.setName(req.getName());
        p.setIdCard(req.getIdCard());
        p.setPhone(req.getPhone());
        p.setGender(req.getGender());
        return patientRepository.save(p);
    }

    @Transactional
    public Patient update(Long userId, Long id, PatientRequest req) {
        Patient p = patientRepository.findById(id)
                .orElseThrow(() -> new BusinessException("就诊人不存在"));
        if (!p.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权操作");
        }
        p.setName(req.getName());
        p.setIdCard(req.getIdCard());
        p.setPhone(req.getPhone());
        p.setGender(req.getGender());
        return patientRepository.save(p);
    }

    @Transactional
    public void delete(Long userId, Long id) {
        Patient p = patientRepository.findById(id)
                .orElseThrow(() -> new BusinessException("就诊人不存在"));
        if (!p.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权操作");
        }
        patientRepository.deleteById(id);
    }
}
