package com.knowvia.knowvia.service;

import org.springframework.stereotype.Service;
import com.knowvia.knowvia.entity.LiveClass;
import com.knowvia.knowvia.repository.LiveClassRepository;

@Service
public class LiveClassService {

    private final LiveClassRepository repo;

    public LiveClassService(LiveClassRepository repo) {
        this.repo = repo;
    }

    // Teacher starts live class
    public void startLive(Long classId, Long teacherId) {
        LiveClass lc = new LiveClass();
        lc.setClassId(classId);
        lc.setTeacherId(teacherId);
        lc.setLive(true);
        repo.save(lc);
    }

    // Student checks if class is live
    public boolean isClassLive(Long classId) {
        return repo.findByClassIdAndIsLiveTrue(classId).isPresent();
    }
}
