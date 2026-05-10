package com.hospital.appointment.controller;

import com.hospital.appointment.common.ApiResponse;
import com.hospital.appointment.entity.Department;
import com.hospital.appointment.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public ApiResponse<List<Department>> list(@RequestParam(required = false) String keyword) {
        return ApiResponse.success(departmentService.list(keyword));
    }
}
