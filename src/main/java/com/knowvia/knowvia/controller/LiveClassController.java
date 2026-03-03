package com.knowvia.knowvia.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.knowvia.knowvia.service.LiveClassService;

@RestController
@RequestMapping("/api/live")
@CrossOrigin("*")
public class LiveClassController {

    private final LiveClassService service;

    public LiveClassController(LiveClassService service) {
        this.service = service;
    }

    // Teacher starts live class
    @PostMapping("/start")
    public Map<String, String> startLive(@RequestBody Map<String, String> body) {
        Long classId = Long.parseLong(body.get("classId"));
        Long teacherId = Long.parseLong(body.get("teacherId"));

        service.startLive(classId, teacherId);
        return Map.of("status", "LIVE_STARTED");
    }

    // Student checks live status
    @GetMapping("/status/{classId}")
    public Map<String, Boolean> checkStatus(@PathVariable Long classId) {
        return Map.of("live", service.isClassLive(classId));
    }
}
