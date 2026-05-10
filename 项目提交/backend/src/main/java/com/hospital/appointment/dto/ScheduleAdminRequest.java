package com.hospital.appointment.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ScheduleAdminRequest {
    @NotNull
    private Long doctorId;
    @NotNull
    private LocalDate scheduleDate;
    @NotNull
    private String timeSlot;       // AM / PM
    @NotNull
    private Integer totalCount;
    private String status;         // AVAILABLE / STOPPED
}
