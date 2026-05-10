package com.hospital.appointment.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AppointmentVO {
    private Long id;
    private String appointmentNo;
    private Long patientId;
    private String patientName;
    private String patientIdCard;
    private Long departmentId;
    private String departmentName;
    private Long doctorId;
    private String doctorName;
    private String doctorTitle;
    private LocalDate scheduleDate;
    private String timeSlot;
    private String status;
    private String notifyStatus;
    private LocalDateTime createdAt;
    private LocalDateTime cancelledAt;
    private boolean cancellable;
}
