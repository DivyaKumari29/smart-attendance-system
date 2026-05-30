package com.smartattendance.controller;

import com.smartattendance.entity.Student;
import com.smartattendance.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // Add Student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // Get All Students
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get Student By ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    // Update Student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        Student s = repository.findById(id).orElseThrow();

        s.setName(student.getName());
        s.setEmail(student.getEmail());
        s.setDepartment(student.getDepartment());

        return repository.save(s);
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        repository.deleteById(id);

        return "Student Deleted Successfully";
    }

    // Search Student By Name
    @GetMapping("/search")
    public List<Student> searchStudent(
            @RequestParam String name) {

        return repository.findByNameContainingIgnoreCase(name);
    }
}