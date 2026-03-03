package com.knowvia.knowvia.controller;

import com.knowvia.knowvia.entity.Doubt;
import com.knowvia.knowvia.repository.DoubtRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/api/doubts")
@CrossOrigin("*")
public class DoubtController {

    @Autowired
    private DoubtRepository doubtRepository;

    // ✅ STUDENT POST DOUBT
    @PostMapping("/ask")
    public ResponseEntity<?> askDoubt(
            @RequestParam("question") String question,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        try {
            Doubt doubt = new Doubt();
            doubt.setQuestion(question);
            doubt.setAskedBy("Student"); // later replace with login username

            if (image != null && !image.isEmpty()) {

                String uploadDir = System.getProperty("user.dir")
                        + File.separator + "uploads"
                        + File.separator + "doubts";

                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                File savedFile = new File(uploadDir, image.getOriginalFilename());
                image.transferTo(savedFile);

                doubt.setImagePath("uploads/doubts/" + image.getOriginalFilename());
            }

            doubtRepository.save(doubt);
            return ResponseEntity.ok("Doubt posted successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to post doubt");
        }
    }

    // ✅ TEACHER VIEW ALL DOUBTS
    @GetMapping("/all")
    public ResponseEntity<?> getAllDoubts() {
        return ResponseEntity.ok(doubtRepository.findAll());
    }

    // ✅ TEACHER REPLY
    @PostMapping("/reply/{id}")
    public ResponseEntity<?> replyToDoubt(
            @PathVariable Long id,
            @RequestParam("reply") String reply
    ) {
        return doubtRepository.findById(id)
                .map(doubt -> {
                    doubt.setReply(reply);
                    doubtRepository.save(doubt);
                    return ResponseEntity.ok("Reply submitted");
                })
                .orElse(ResponseEntity.status(404).body("Doubt not found"));
    }
    @DeleteMapping("/delete/{id}")
public ResponseEntity<String> deleteDoubt(@PathVariable Long id){
    doubtRepository.deleteById(id);
    return ResponseEntity.ok("Doubt Deleted Successfully");
}
}