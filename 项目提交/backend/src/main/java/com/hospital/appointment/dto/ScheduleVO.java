package com.hospital.appointment.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ScheduleVO {
    private Long id;
    private Long doctorId;
    private String doctorName;
    private String doctorTitle;
    private LocalDate scheduleDate;
    private String timeSlot;
    private Integer totalCount;
    private Integer bookedCount;
    private Integer remaining;
    private String status;
}
