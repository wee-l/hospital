package com.hospital.appointment.controller;

import com.hospital.appointment.common.ApiResponse;
import com.hospital.appointment.dto.AppointmentRequest;
import com.hospital.appointment.dto.AppointmentVO;
import com.hospital.appointment.security.SecurityUtil;
import com.hospital.appointment.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ApiResponse<AppointmentVO> book(@Valid @RequestBody AppointmentRequest req) {
        return ApiResponse.success(appointmentService.book(SecurityUtil.currentUserId(), req));
    }

    @GetMapping
    public ApiResponse<List<AppointmentVO>> mine() {
        return ApiResponse.success(appointmentService.listMine(SecurityUtil.currentUserId()));
    }

    @GetMapping("/{id}")
    public ApiResponse<AppointmentVO> detail(@PathVariable Long id) {
        return ApiResponse.success(appointmentService.detail(SecurityUtil.currentUserId(), id));
    }

    @PostMapping("/{id}/cancel")
    public ApiResponse<?> cancel(@PathVariable Long id) {
        appointmentService.cancel(SecurityUtil.currentUserId(), id);
        return ApiResponse.success();
    }
}
