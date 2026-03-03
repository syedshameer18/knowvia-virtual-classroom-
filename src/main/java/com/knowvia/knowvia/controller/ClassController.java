package com.knowvia.knowvia.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.knowvia.knowvia.entity.Classroom;
import com.knowvia.knowvia.repository.ClassroomRepository;
import com.knowvia.knowvia.service.ClassService;

@RestController
@RequestMapping("/api/classes")
@CrossOrigin("*")
public class ClassController {

    private final ClassService classService;
    private final ClassroomRepository classroomRepo;

    public ClassController(ClassService classService,
                           ClassroomRepository classroomRepo) {
        this.classService = classService;
        this.classroomRepo = classroomRepo;
    }

    // ✅ CREATE CLASS (TEACHER)
    @PostMapping("/create")
    public Classroom createClass(@RequestBody Map<String, String> body) {

        Classroom classroom = new Classroom();
        classroom.setClassName(body.get("className"));
        classroom.setJoinCode(body.get("joinCode"));
        classroom.setTeacherId(Long.parseLong(body.get("teacherId")));
        classroom.setLive(false);

        return classroomRepo.save(classroom);
    }

    // ✅ JOIN CLASS (STUDENT)
    // ✅ JOIN CLASS (STUDENT) — FIXED
@PostMapping("/join")
public Map<String, Object> joinClass(@RequestBody Map<String, String> body) {

    String joinCode = body.get("joinCode");
    Long studentId = Long.parseLong(body.get("studentId"));

    Classroom classroom = classroomRepo.findByJoinCode(joinCode).orElse(null);

    if (classroom == null) {
        return Map.of("status", "INVALID_CODE");
    }

    // optional: save student-class mapping later
    // classService.joinClass(joinCode, studentId);

    return Map.of(
        "status", "SUCCESS",
        "classId", classroom.getId() // 🔥 THIS FIXES EVERYTHING
    );
}

    // ✅ GET STUDENT CLASSES
    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentClasses(@PathVariable Long studentId) {
        return ResponseEntity.ok(
                classService.getClassesByStudent(studentId)
        );
    }

    // ✅ START LIVE CLASS (TEACHER)
    @PostMapping("/live/start")
    public ResponseEntity<?> startLive(@RequestBody Map<String, Long> body) {

        Classroom classroom = classroomRepo
                .findById(body.get("classId"))
                .orElseThrow();

        classroom.setLive(true);
        classroomRepo.save(classroom);

        return ResponseEntity.ok(Map.of("status", "LIVE_STARTED"));
    }

    // ✅ STOP LIVE CLASS (TEACHER)
    @PostMapping("/live/stop")
    public ResponseEntity<?> stopLive(@RequestBody Map<String, Long> body) {

        Classroom classroom = classroomRepo
                .findById(body.get("classId"))
                .orElseThrow();

        classroom.setLive(false);
        classroomRepo.save(classroom);

        return ResponseEntity.ok(Map.of("status", "LIVE_STOPPED"));
    }
}
