package com.hospital.appointment.controller;

import com.hospital.appointment.common.ApiResponse;
import com.hospital.appointment.entity.Doctor;
import com.hospital.appointment.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public ApiResponse<List<Doctor>> list(@RequestParam(required = false) Long departmentId,
                                          @RequestParam(required = false) String keyword) {
        if (keyword != null && !keyword.isBlank()) {
            return ApiResponse.success(doctorService.search(keyword));
        }
        if (departmentId != null) {
            return ApiResponse.success(doctorService.listByDepartment(departmentId));
        }
        return ApiResponse.success(List.of());
    }

    @GetMapping("/{id}")
    public ApiResponse<Doctor> get(@PathVariable Long id) {
        return ApiResponse.success(doctorService.get(id));
    }
}
