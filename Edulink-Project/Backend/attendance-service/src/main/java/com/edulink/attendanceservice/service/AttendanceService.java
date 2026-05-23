package com.edulink.attendanceservice.service;

import com.edulink.attendanceservice.entity.Attendance;
import com.edulink.attendanceservice.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;

    @Autowired
    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public Attendance markAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> markAttendanceBulk(List<Attendance> records) {
        return attendanceRepository.saveAll(records);
    }

    public List<Attendance> getAttendanceByRollNumber(String rollNumber) {
        return attendanceRepository.findByRollNumber(rollNumber);
    }

    public List<Attendance> getAttendanceReport(String schoolId) {
        return attendanceRepository.findBySchoolId(schoolId);
    }

    public List<Attendance> getAttendanceByEmail(String email) {
        return attendanceRepository.findByMarkedBy(email);
    }


    public List<Map<String, Object>> getProgressByCourse(Long courseId) {
        List<Attendance> records = attendanceRepository.findByCourseId(courseId);

        Map<String, List<Attendance>> grouped = records.stream()
            .collect(Collectors.groupingBy(Attendance::getRollNumber));

        List<Map<String, Object>> result = new ArrayList<>();
        grouped.forEach((rollNumber, recs) -> {
            long total   = recs.size();
            long present = recs.stream().filter(r -> "PRESENT".equals(r.getStatus())).count();
            long absent  = recs.stream().filter(r -> "ABSENT".equals(r.getStatus())).count();
            long od      = recs.stream().filter(r -> "OD".equals(r.getStatus())).count();
            double pct   = total > 0 ? ((present + od) * 100.0) / total : 0.0;

            Map<String, Object> row = new LinkedHashMap<>();
            row.put("rollNumber",  rollNumber);
            row.put("total",       total);
            row.put("present",     present);
            row.put("absent",      absent);
            row.put("od",          od);
            row.put("percentage",  Math.round(pct * 10.0) / 10.0);
            result.add(row);
        });
        return result;
    }

    public List<Map<String, Object>> getLowAttendanceStudents(Long courseId) {
        return getProgressByCourse(courseId).stream()
            .filter(s -> (double) s.get("percentage") < 50.0)
            .collect(Collectors.toList());
    }
}
