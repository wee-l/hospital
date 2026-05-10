package com.hospital.appointment.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "schedule")
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(name = "schedule_date")
    private LocalDate scheduleDate;

    @Column(name = "time_slot")
    private String timeSlot;

    @Column(name = "total_count")
    private Integer totalCount;

    @Column(name = "booked_count")
    private Integer bookedCount;

    private String status;
}
