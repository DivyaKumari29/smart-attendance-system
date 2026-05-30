package com.smartattendance.controller;
import com.smartattendance.repository.AttendanceRepository;
import com.smartattendance.entity.Attendance;
import org.springframework.web.bind.annotation.*;
import com.smartattendance.service.AttendanceService;
import com.smartattendance.entity.DashboardResponse;

import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceRepository repository;

    private final AttendanceService service;

    public AttendanceController(
            AttendanceRepository repository,
            AttendanceService service) {

        this.repository = repository;
        this.service = service;
    }

    @PostMapping
    public Attendance markAttendance(
            @RequestBody Attendance attendance) {

        return repository.save(attendance);
    }

    @GetMapping
    public List<Attendance> getAttendance() {
        return repository.findAll();
    }
    @GetMapping("/student/{studentId}")
    public List<Attendance> getAttendanceByStudent(
            @PathVariable Long studentId) {

        return repository.findByStudentId(studentId);
    }

    @GetMapping("/{id}")
    public Attendance getAttendanceById(
            @PathVariable Long id) {

        return repository.findById(id).orElseThrow();
    }
    @GetMapping("/date/{date}")
    public List<Attendance> getAttendanceByDate(
            @PathVariable String date) {

        return repository.findByDate(date);

    }

    @GetMapping("/percentage/{studentId}")
    public double getAttendancePercentage(
            @PathVariable Long studentId) {

        return service.getAttendancePercentage(studentId);
    }
    @GetMapping("/dashboard")
    public DashboardResponse getDashboard() {

        return service.getDashboard();
    }
    @PutMapping("/{id}")
    public Attendance updateAttendance(
            @PathVariable Long id,
            @RequestBody Attendance attendance) {

        Attendance a = repository.findById(id).orElseThrow();

        a.setStudentId(attendance.getStudentId());
        a.setDate(attendance.getDate());
        a.setStatus(attendance.getStatus());

        return repository.save(a);
    }
    @DeleteMapping("/{id}")
    public String deleteAttendance(
            @PathVariable Long id) {

        repository.deleteById(id);

        return "Attendance Deleted Successfully";
    }
}