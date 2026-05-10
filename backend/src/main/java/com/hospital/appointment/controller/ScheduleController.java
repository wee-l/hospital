package com.hospital.appointment.controller;

import com.hospital.appointment.common.ApiResponse;
import com.hospital.appointment.dto.ScheduleVO;
import com.hospital.appointment.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping
    public ApiResponse<List<ScheduleVO>> list(@RequestParam Long doctorId,
                                              @RequestParam(defaultValue = "7") int days) {
        return ApiResponse.success(scheduleService.listByDoctor(doctorId, days));
    }

    @GetMapping("/{id}")
    public ApiResponse<ScheduleVO> getById(@PathVariable Long id) {
        return ApiResponse.success(scheduleService.getById(id));
    }
}
