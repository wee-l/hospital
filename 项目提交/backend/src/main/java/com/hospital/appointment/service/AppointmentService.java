package com.hospital.appointment.service;

import com.hospital.appointment.dto.AppointmentRequest;
import com.hospital.appointment.dto.AppointmentVO;
import com.hospital.appointment.entity.*;
import com.hospital.appointment.exception.BusinessException;
import com.hospital.appointment.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AppointmentService {

    private static final long CANCEL_WINDOW_MINUTES = 30L;

    private final AppointmentRepository appointmentRepository;
    private final ScheduleRepository scheduleRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public AppointmentVO book(Long userId, AppointmentRequest req) {
        Patient patient = patientRepository.findById(req.getPatientId())
                .orElseThrow(() -> new BusinessException("就诊人不存在"));
        if (!patient.getUserId().equals(userId)) {
            throw new BusinessException(403, "就诊人不属于当前账号");
        }
        // pessimistic lock to prevent overbooking
        Schedule schedule = scheduleRepository.findByIdForUpdate(req.getScheduleId())
                .orElseThrow(() -> new BusinessException("号源不存在"));

        if ("STOPPED".equals(schedule.getStatus())) {
            throw new BusinessException("该号源已停诊");
        }
        if (schedule.getBookedCount() >= schedule.getTotalCount()) {
            throw new BusinessException("号源已约满");
        }

        Doctor doctor = doctorRepository.findById(schedule.getDoctorId())
                .orElseThrow(() -> new BusinessException("医生信息错误"));

        // 同一就诊人同一科室同一天只能预约一次
        appointmentRepository.findActiveSameDay(patient.getId(), doctor.getDepartmentId(),
                schedule.getScheduleDate())
            .ifPresent(a -> {
                throw new BusinessException("该就诊人当天已预约本科室");
            });

        schedule.setBookedCount(schedule.getBookedCount() + 1);
        if (schedule.getBookedCount().equals(schedule.getTotalCount())) {
            schedule.setStatus("FULL");
        }
        scheduleRepository.save(schedule);

        Appointment a = new Appointment();
        a.setAppointmentNo(generateNo());
        a.setUserId(userId);
        a.setPatientId(patient.getId());
        a.setDepartmentId(doctor.getDepartmentId());
        a.setDoctorId(doctor.getId());
        a.setScheduleId(schedule.getId());
        a.setScheduleDate(schedule.getScheduleDate());
        a.setTimeSlot(schedule.getTimeSlot());
        a.setStatus("PENDING");
        a.setNotifyStatus("NOT_SENT");
        appointmentRepository.save(a);

        // 模拟发送通知
        log.info("[NOTIFY] 预约成功通知 -> 就诊人={} 手机={} 预约号={} 日期={} 时段={} 医生={}",
                patient.getName(), patient.getPhone(), a.getAppointmentNo(),
                a.getScheduleDate(), a.getTimeSlot(), doctor.getName());
        a.setNotifyStatus("SENT");
        appointmentRepository.save(a);

        return toVO(a, patient, doctor,
                departmentRepository.findById(doctor.getDepartmentId()).orElse(null));
    }

    public List<AppointmentVO> listMine(Long userId) {
        List<Appointment> list = appointmentRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return list.stream().map(this::enrich).toList();
    }

    public AppointmentVO detail(Long userId, Long id) {
        Appointment a = appointmentRepository.findById(id)
                .orElseThrow(() -> new BusinessException("预约不存在"));
        if (!a.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权查看");
        }
        return enrich(a);
    }

    @Transactional
    public void cancel(Long userId, Long id) {
        Appointment a = appointmentRepository.findById(id)
                .orElseThrow(() -> new BusinessException("预约不存在"));
        if (!a.getUserId().equals(userId)) {
            throw new BusinessException(403, "无权操作");
        }
        if (!"PENDING".equals(a.getStatus())) {
            throw new BusinessException("该预约已不可取消");
        }
        if (Duration.between(a.getCreatedAt(), LocalDateTime.now()).toMinutes() > CANCEL_WINDOW_MINUTES) {
            throw new BusinessException("超过30分钟，已无法取消");
        }
        a.setStatus("CANCELLED");
        a.setCancelledAt(LocalDateTime.now());
        appointmentRepository.save(a);

        Schedule schedule = scheduleRepository.findByIdForUpdate(a.getScheduleId()).orElse(null);
        if (schedule != null) {
            schedule.setBookedCount(Math.max(0, schedule.getBookedCount() - 1));
            if ("FULL".equals(schedule.getStatus())) {
                schedule.setStatus("AVAILABLE");
            }
            scheduleRepository.save(schedule);
        }
    }

    private AppointmentVO enrich(Appointment a) {
        Patient p = patientRepository.findById(a.getPatientId()).orElse(null);
        Doctor d = doctorRepository.findById(a.getDoctorId()).orElse(null);
        Department dept = departmentRepository.findById(a.getDepartmentId()).orElse(null);
        return toVO(a, p, d, dept);
    }

    private AppointmentVO toVO(Appointment a, Patient p, Doctor d, Department dept) {
        AppointmentVO vo = new AppointmentVO();
        vo.setId(a.getId());
        vo.setAppointmentNo(a.getAppointmentNo());
        vo.setPatientId(a.getPatientId());
        if (p != null) {
            vo.setPatientName(p.getName());
            vo.setPatientIdCard(p.getIdCard());
        }
        vo.setDepartmentId(a.getDepartmentId());
        if (dept != null) vo.setDepartmentName(dept.getName());
        vo.setDoctorId(a.getDoctorId());
        if (d != null) {
            vo.setDoctorName(d.getName());
            vo.setDoctorTitle(d.getTitle());
        }
        vo.setScheduleDate(a.getScheduleDate());
        vo.setTimeSlot(a.getTimeSlot());
        vo.setStatus(a.getStatus());
        vo.setNotifyStatus(a.getNotifyStatus());
        vo.setCreatedAt(a.getCreatedAt());
        vo.setCancelledAt(a.getCancelledAt());
        boolean cancellable = "PENDING".equals(a.getStatus())
                && a.getCreatedAt() != null
                && Duration.between(a.getCreatedAt(), LocalDateTime.now()).toMinutes() <= CANCEL_WINDOW_MINUTES;
        vo.setCancellable(cancellable);
        return vo;
    }

    private String generateNo() {
        return "YY" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    // ----- admin stats -----
    public Map<String, Object> dailyStats(java.time.LocalDate date) {
        Map<String, Object> m = new HashMap<>();
        m.put("date", date);
        m.put("count", appointmentRepository.countByDate(date));
        return m;
    }

    public List<Map<String, Object>> deptRanking() {
        List<Object[]> rows = appointmentRepository.countGroupByDepartment();
        return rows.stream().map(row -> {
            Map<String, Object> m = new HashMap<>();
            Long deptId = (Long) row[0];
            Long cnt = (Long) row[1];
            String name = departmentRepository.findById(deptId).map(Department::getName).orElse("未知");
            m.put("departmentId", deptId);
            m.put("departmentName", name);
            m.put("count", cnt);
            return m;
        }).toList();
    }
}
