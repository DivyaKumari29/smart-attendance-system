package com.smartattendance.service;

import com.smartattendance.entity.Attendance;
import com.smartattendance.entity.DashboardResponse;
import com.smartattendance.repository.AttendanceRepository;
import com.smartattendance.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository repository;
    private final StudentRepository studentRepository;

    public AttendanceService(
            AttendanceRepository repository,
            StudentRepository studentRepository) {

        this.repository = repository;
        this.studentRepository = studentRepository;
    }

    public double getAttendancePercentage(Long studentId) {

        List<Attendance> list =
                repository.findByStudentId(studentId);

        if (list.isEmpty()) {
            return 0;
        }

        long presentCount = list.stream()
                .filter(a -> a.getStatus()
                        .equalsIgnoreCase("PRESENT"))
                .count();

        return (presentCount * 100.0) / list.size();
    }

    public DashboardResponse getDashboard() {

        long totalStudents = studentRepository.count();

        long totalAttendanceRecords = repository.count();

        long presentCount = repository.findAll()
                .stream()
                .filter(a -> a.getStatus()
                        .equalsIgnoreCase("PRESENT"))
                .count();

        long absentCount = repository.findAll()
                .stream()
                .filter(a -> a.getStatus()
                        .equalsIgnoreCase("ABSENT"))
                .count();

        return new DashboardResponse(
                totalStudents,
                totalAttendanceRecords,
                presentCount,
                absentCount
        );
    }
}