package com.hospital.appointment.service;

import com.hospital.appointment.dto.ScheduleAdminRequest;
import com.hospital.appointment.dto.ScheduleVO;
import com.hospital.appointment.entity.Doctor;
import com.hospital.appointment.entity.Schedule;
import com.hospital.appointment.exception.BusinessException;
import com.hospital.appointment.repository.DoctorRepository;
import com.hospital.appointment.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final DoctorRepository doctorRepository;

    public ScheduleVO getById(Long id) {
        Schedule s = scheduleRepository.findById(id)
                .orElseThrow(() -> new BusinessException("排班不存在"));
        Doctor d = doctorRepository.findById(s.getDoctorId())
                .orElseThrow(() -> new BusinessException("医生不存在"));
        return toVO(s, d);
    }

    public List<ScheduleVO> listByDoctor(Long doctorId, int days) {
        Doctor d = doctorRepository.findById(doctorId).orElseThrow(() -> new BusinessException("医生不存在"));
        LocalDate today = LocalDate.now();
        LocalDate end = today.plusDays(days - 1);
        List<Schedule> schedules = scheduleRepository
                .findByDoctorIdAndScheduleDateBetweenOrderByScheduleDateAscTimeSlotAsc(doctorId, today, end);
        return schedules.stream().map(s -> toVO(s, d)).toList();
    }

    private ScheduleVO toVO(Schedule s, Doctor d) {
        ScheduleVO vo = new ScheduleVO();
        vo.setId(s.getId());
        vo.setDoctorId(s.getDoctorId());
        vo.setDoctorName(d.getName());
        vo.setDoctorTitle(d.getTitle());
        vo.setScheduleDate(s.getScheduleDate());
        vo.setTimeSlot(s.getTimeSlot());
        vo.setTotalCount(s.getTotalCount());
        vo.setBookedCount(s.getBookedCount());
        vo.setRemaining(Math.max(0, s.getTotalCount() - s.getBookedCount()));
        // Status auto-derive: full if no remaining and not stopped
        String status = s.getStatus();
        if (!"STOPPED".equals(status) && vo.getRemaining() == 0) {
            status = "FULL";
        }
        vo.setStatus(status);
        return vo;
    }

    @Transactional
    public Schedule adminUpsert(ScheduleAdminRequest req) {
        Doctor d = doctorRepository.findById(req.getDoctorId())
                .orElseThrow(() -> new BusinessException("医生不存在"));
        Optional<Schedule> existing = scheduleRepository
                .findByDoctorIdAndScheduleDateBetweenOrderByScheduleDateAscTimeSlotAsc(
                        d.getId(), req.getScheduleDate(), req.getScheduleDate())
                .stream()
                .filter(s -> s.getTimeSlot().equals(req.getTimeSlot()))
                .findFirst();
        Schedule s = existing.orElseGet(Schedule::new);
        s.setDoctorId(d.getId());
        s.setScheduleDate(req.getScheduleDate());
        s.setTimeSlot(req.getTimeSlot());
        s.setTotalCount(req.getTotalCount());
        if (s.getBookedCount() == null) s.setBookedCount(0);
        if (req.getStatus() != null) s.setStatus(req.getStatus());
        else if (s.getStatus() == null) s.setStatus("AVAILABLE");
        if (req.getTotalCount() < s.getBookedCount()) {
            throw new BusinessException("总号源数不能小于已预约数(" + s.getBookedCount() + ")");
        }
        return scheduleRepository.save(s);
    }
}
