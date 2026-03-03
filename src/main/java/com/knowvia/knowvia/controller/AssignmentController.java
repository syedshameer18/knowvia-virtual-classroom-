package com.knowvia.knowvia.controller;

import java.util.List;

import com.knowvia.knowvia.entity.Assignment;
import com.knowvia.knowvia.repository.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin("*")
public class AssignmentController {

    @Autowired
    private AssignmentRepository assignmentRepository;

    // ✅ CREATE ASSIGNMENT
    @PostMapping("/create")
    public ResponseEntity<?> createAssignment(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("subject") String subject,
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam("deadline") String deadline
    ) {
        try {
            Assignment assignment = new Assignment();
            assignment.setTitle(title);
            assignment.setDescription(description);
            assignment.setSubject(subject);
            assignment.setDeadline(LocalDateTime.parse(deadline));

            if (file != null && !file.isEmpty()) {
                String uploadDir = System.getProperty("user.dir")
                        + File.separator + "uploads"
                        + File.separator + "assignments";

                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                String filePath = uploadDir + File.separator + file.getOriginalFilename();
                file.transferTo(new File(filePath));

                assignment.setFileName(file.getOriginalFilename());
                assignment.setFilePath(filePath);
            }

            assignmentRepository.save(assignment);
            return ResponseEntity.ok("Assignment created successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error creating assignment");
        }
    }

    // ✅ GET ALL ASSIGNMENTS (FIXED)
    @GetMapping("/all")
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    // ✅ SUBJECT-WISE API
    @GetMapping("/subject/{subject}")
    public List<Assignment> getAssignmentsBySubject(@PathVariable String subject) {
return assignmentRepository.findBySubjectIgnoreCase(subject);
    }
    // ✅ GET ASSIGNMENT BY ID
@GetMapping("/{id}")
public ResponseEntity<?> getAssignmentById(@PathVariable Long id) {
    return assignmentRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}
}