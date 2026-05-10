package com.hospital.appointment.repository;

import com.hospital.appointment.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByUserIdOrderByCreatedAtDesc(Long userId);

    Optional<Appointment> findByAppointmentNo(String no);

    @Query("select a from Appointment a where a.patientId = :patientId and a.departmentId = :deptId and a.scheduleDate = :date and a.status = 'PENDING'")
    Optional<Appointment> findActiveSameDay(@Param("patientId") Long patientId,
                                            @Param("deptId") Long deptId,
                                            @Param("date") LocalDate date);

    @Query("select count(a) from Appointment a where a.scheduleDate = :date")
    long countByDate(@Param("date") LocalDate date);

    @Query("select a.departmentId, count(a) from Appointment a group by a.departmentId order by count(a) desc")
    List<Object[]> countGroupByDepartment();
}
