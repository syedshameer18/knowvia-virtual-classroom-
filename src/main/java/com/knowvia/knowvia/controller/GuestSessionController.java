package com.knowvia.knowvia.controller;

import com.knowvia.knowvia.entity.GuestSession;
import com.knowvia.knowvia.entity.User;
import com.knowvia.knowvia.repository.GuestSessionRepository;
import com.knowvia.knowvia.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/guest")
@CrossOrigin("*")
public class GuestSessionController {

    @Autowired
    private GuestSessionRepository guestRepo;

    @Autowired
    private UserRepository userRepo;

    // ✅ CREATE SESSION
    @PostMapping("/create")
    public ResponseEntity<?> createGuestSession(@RequestBody Map<String, String> body) {

        GuestSession guest = new GuestSession();
        guest.setTitle(body.get("title"));
        guest.setDescription(body.get("description"));
        guest.setSpeakerName(body.get("speakerName"));
        guest.setType(body.get("type"));
        guest.setMeetingLink(body.get("meetingLink"));
        guest.setCreatedBy(body.get("createdBy"));
        guest.setSessionDate(LocalDateTime.parse(body.get("sessionDate")));

        guestRepo.save(guest);

        return ResponseEntity.ok("Guest session created successfully");
    }

    // ✅ GET ALL
    @GetMapping("/all")
    public List<GuestSession> getAllSessions() {
        return guestRepo.findAll();
    }

    // ✅ REGISTER STUDENT + XP (ONLY ONCE)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, Long> body) {

        Long guestId = body.get("guestId");
        Long studentId = body.get("studentId");

        GuestSession guest = guestRepo.findById(guestId).orElse(null);
        User student = userRepo.findById(studentId).orElse(null);

        if (guest == null || student == null) {
            return ResponseEntity.badRequest().body("Invalid data");
        }

        if (guest.getRegisteredStudents().contains(student)) {
            return ResponseEntity.ok("Already Registered");
        }

        guest.getRegisteredStudents().add(student);
        guestRepo.save(guest);

        // 🔥 ADD 20 XP
        student.setXp(student.getXp() + 20);
        userRepo.save(student);

        return ResponseEntity.ok("Registered Successfully +20 XP");
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSession(@PathVariable Long id) {
        guestRepo.deleteById(id);
        return ResponseEntity.ok("Session deleted");
    }
}