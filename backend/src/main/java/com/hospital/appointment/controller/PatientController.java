package com.hospital.appointment.controller;

import com.hospital.appointment.common.ApiResponse;
import com.hospital.appointment.dto.PatientRequest;
import com.hospital.appointment.entity.Patient;
import com.hospital.appointment.security.SecurityUtil;
import com.hospital.appointment.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    public ApiResponse<List<Patient>> list() {
        return ApiResponse.success(patientService.list(SecurityUtil.currentUserId()));
    }

    @PostMapping
    public ApiResponse<Patient> create(@Valid @RequestBody PatientRequest req) {
        return ApiResponse.success(patientService.create(SecurityUtil.currentUserId(), req));
    }

    @PutMapping("/{id}")
    public ApiResponse<Patient> update(@PathVariable Long id, @Valid @RequestBody PatientRequest req) {
        return ApiResponse.success(patientService.update(SecurityUtil.currentUserId(), id, req));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> delete(@PathVariable Long id) {
        patientService.delete(SecurityUtil.currentUserId(), id);
        return ApiResponse.success();
    }
}
