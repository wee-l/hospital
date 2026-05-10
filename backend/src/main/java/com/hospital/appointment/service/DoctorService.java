package com.hospital.appointment.service;

import com.hospital.appointment.entity.Doctor;
import com.hospital.appointment.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public List<Doctor> listByDepartment(Long departmentId) {
        return doctorRepository.findByDepartmentId(departmentId);
    }

    public Doctor get(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    public List<Doctor> search(String name) {
        return doctorRepository.findByNameContaining(name);
    }
}
