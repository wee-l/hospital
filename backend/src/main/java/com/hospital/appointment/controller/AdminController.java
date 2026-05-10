package com.hospital.appointment.controller;

import com.hospital.appointment.common.ApiResponse;
import com.hospital.appointment.dto.ScheduleAdminRequest;
import com.hospital.appointment.entity.Schedule;
import com.hospital.appointment.service.AppointmentService;
import com.hospital.appointment.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ScheduleService scheduleService;
    private final AppointmentService appointmentService;

    @PostMapping("/schedules")
    public ApiResponse<Schedule> upsertSchedule(@Valid @RequestBody ScheduleAdminRequest req) {
        return ApiResponse.success(scheduleService.adminUpsert(req));
    }

    @GetMapping("/stats/daily")
    public ApiResponse<Map<String, Object>> daily(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (date == null) date = LocalDate.now();
        return ApiResponse.success(appointmentService.dailyStats(date));
    }

    @GetMapping("/stats/department")
    public ApiResponse<List<Map<String, Object>>> deptStats() {
        return ApiResponse.success(appointmentService.deptRanking());
    }
}
