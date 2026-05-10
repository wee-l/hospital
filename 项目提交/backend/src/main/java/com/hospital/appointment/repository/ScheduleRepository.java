package com.hospital.appointment.repository;

import com.hospital.appointment.entity.Schedule;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    List<Schedule> findByDoctorIdAndScheduleDateBetweenOrderByScheduleDateAscTimeSlotAsc(
            Long doctorId, LocalDate start, LocalDate end);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Schedule s where s.id = :id")
    Optional<Schedule> findByIdForUpdate(@Param("id") Long id);

    @Query("select count(a) from Appointment a where a.scheduleDate = :date and a.status = 'PENDING'")
    long countPendingByDate(@Param("date") LocalDate date);
}
