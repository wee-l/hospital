package com.hospital.appointment.service;

import com.hospital.appointment.entity.Department;
import com.hospital.appointment.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public List<Department> list(String keyword) {
        if (keyword != null && !keyword.isBlank()) {
            return departmentRepository.findByNameContaining(keyword);
        }
        return departmentRepository.findAllByOrderBySortOrderAsc();
    }
}
