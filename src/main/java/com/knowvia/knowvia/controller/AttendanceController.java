package com.knowvia.knowvia.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.knowvia.knowvia.entity.Attendance;
import com.knowvia.knowvia.entity.User;
import com.knowvia.knowvia.repository.AttendanceRepository;
import com.knowvia.knowvia.repository.UserRepository;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin("*")
public class AttendanceController {

    @Autowired
    private AttendanceRepository attendanceRepo;

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/students")
    public List<User> getStudents() {
        return userRepo.findAll()
                .stream()
                .filter(u -> "STUDENT".equals(u.getRole()))
                .toList();
    }

    // ✅ MARK ATTENDANCE + XP
    @PostMapping("/mark")
    public String markAttendance(@RequestBody Map<String, Object> body) {

        Long studentId = Long.valueOf(body.get("studentId").toString());
        boolean present = Boolean.parseBoolean(body.get("present").toString());

        User student = userRepo.findById(studentId).orElse(null);
        if (student == null) return "Student not found";

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setDate(LocalDate.now());
        attendance.setPresent(present);

        attendanceRepo.save(attendance);

        // ✅ Add XP only if present
        if (present && "STUDENT".equals(student.getRole())) {
            student.setXp(student.getXp() + 10);
            userRepo.save(student);
        }

        return "Attendance marked successfully";
    }

    // ✅ STUDENT ATTENDANCE BY ID
    @GetMapping("/student/{id}")
    public List<Attendance> studentAttendance(@PathVariable Long id) {
        return attendanceRepo.findByStudentId(id);
    }
}