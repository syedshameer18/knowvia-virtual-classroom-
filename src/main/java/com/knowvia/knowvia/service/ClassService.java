package com.knowvia.knowvia.service;
 import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.knowvia.knowvia.entity.ClassStudent;
import com.knowvia.knowvia.entity.Classroom;
import com.knowvia.knowvia.repository.ClassStudentRepository;
import com.knowvia.knowvia.repository.ClassroomRepository;

@Service
public class ClassService {

    private final ClassroomRepository classroomRepo;
    private final ClassStudentRepository classStudentRepo;

    // ✅ Constructor (NO Lombok)
    public ClassService(ClassroomRepository classroomRepo,
                        ClassStudentRepository classStudentRepo) {
        this.classroomRepo = classroomRepo;
        this.classStudentRepo = classStudentRepo;
    }

   public String joinClass(String joinCode, Long studentId) {

    Classroom classroom = classroomRepo
            .findByJoinCode(joinCode)
            .orElse(null);

    if (classroom == null) {
        return "INVALID_CODE";
    }

    // 🔴 NEW CHECK: class must be LIVE
    if (!classroom.isLive()) {
        return "CLASS_NOT_LIVE";
    }

    boolean alreadyJoined =
            classStudentRepo.existsByClassIdAndStudentId(
                    classroom.getId(), studentId
            );

    if (alreadyJoined) {
        return "ALREADY_JOINED";
    }

    ClassStudent cs = new ClassStudent();
    cs.setClassId(classroom.getId());
    cs.setStudentId(studentId);

    classStudentRepo.save(cs);

    return "SUCCESS";
}

public List<Classroom> getClassesByStudent(Long studentId) {

    List<ClassStudent> relations =
            classStudentRepo.findByStudentId(studentId);

    List<Long> classIds = relations.stream()
            .map(ClassStudent::getClassId)
            .collect(Collectors.toList());

    return classroomRepo.findAllById(classIds);
}

}
