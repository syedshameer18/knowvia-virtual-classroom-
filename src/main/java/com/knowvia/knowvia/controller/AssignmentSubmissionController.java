package com.knowvia.knowvia.controller;

import com.knowvia.knowvia.entity.AssignmentSubmission;
import com.knowvia.knowvia.entity.User;
import com.knowvia.knowvia.repository.AssignmentSubmissionRepository;
import com.knowvia.knowvia.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/api/submissions")
@CrossOrigin("*")
public class AssignmentSubmissionController {

    @Autowired
    private AssignmentSubmissionRepository submissionRepository;

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/submit")
    public ResponseEntity<?> submitAssignment(
            @RequestParam("assignmentId") Long assignmentId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("studentEmail") String studentEmail
    ) {
        try {
            String uploadDir = System.getProperty("user.dir")
                    + File.separator + "uploads"
                    + File.separator + "submissions";

            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            File savedFile = new File(uploadDir, file.getOriginalFilename());
            file.transferTo(savedFile);

            AssignmentSubmission submission = new AssignmentSubmission();
            submission.setAssignmentId(assignmentId);
            submission.setStudentEmail(studentEmail);
            submission.setFileName(file.getOriginalFilename());
            submission.setFilePath("uploads/submissions/" + file.getOriginalFilename());

            submissionRepository.save(submission);

            // ✅ ADD XP
            User student = userRepo.findByEmail(studentEmail).orElse(null);
            if (student != null && "STUDENT".equals(student.getRole())) {
                student.setXp(student.getXp() + 10);
                userRepo.save(student);
            }

            return ResponseEntity.ok("Assignment submitted + XP added");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Submission failed");
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllSubmissions() {
        return ResponseEntity.ok(submissionRepository.findAll());
    }
    @DeleteMapping("/delete/{id}")
public ResponseEntity<?> deleteSubmission(@PathVariable Long id){
    try {

        AssignmentSubmission submission = submissionRepository.findById(id).orElse(null);

        if(submission == null){
            return ResponseEntity.badRequest().body("Submission not found");
        }

        // 🔥 Delete file from folder
        String filePath = System.getProperty("user.dir") + File.separator + submission.getFilePath();
        File file = new File(filePath);
        if(file.exists()){
            file.delete();
        }

        submissionRepository.deleteById(id);

        return ResponseEntity.ok("Submission Deleted Successfully");

    } catch (Exception e){
        e.printStackTrace();
        return ResponseEntity.status(500).body("Delete failed");
    }
}
}