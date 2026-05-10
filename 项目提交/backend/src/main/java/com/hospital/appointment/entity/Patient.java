package com.hospital.appointment.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "patient")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    private String name;

    @Column(name = "id_card")
    private String idCard;

    private String phone;
    private String gender;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
