package com.hospital.appointment.repository;

import com.hospital.appointment.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    List<Department> findAllByOrderBySortOrderAsc();
    List<Department> findByNameContaining(String name);
}
